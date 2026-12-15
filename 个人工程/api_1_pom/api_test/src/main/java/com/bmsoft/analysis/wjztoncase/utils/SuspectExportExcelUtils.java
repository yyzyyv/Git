package com.bmsoft.analysis.wjztoncase.utils;

import com.bmsoft.analysis.wjztoncase.model.ExportExcelModel;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.util.CellRangeAddress;

/**
 * <pre>项目名称:ssm-ztree
 * 文件名称:SuspectExportExcelUtils.java
 * 包名:com.jk.until
 * 创建日期:2017年11月22日上午11:00:17
 * Copyright (c) 2017,yangpei310@163.com All Rights Reserved.</pre>
 */
public class SuspectExportExcelUtils {

  private static Integer curRow = 0;

  //显示的导出表的标题
  private String title;
  //显示的导出表的标题
  private String sheetName;
  //从数据库查询的数据
  private List<Object> dataList2 = new ArrayList<>();

  private HttpServletResponse response;

  private List<ExportExcelModel> exportExcelModelList;

  //构造方法，传入要导出的数据
  public SuspectExportExcelUtils(HttpServletResponse response, String title,
      String sheetName, List<ExportExcelModel> exportExcelModelList, List<Object> dataList2) {
    this.response = response;
    this.title = title;
    this.sheetName = sheetName;
    this.exportExcelModelList = exportExcelModelList;
    this.dataList2 = dataList2;
  }

  /*   * 导出数据
   * */
  public void export1() throws Exception {

    try {
      curRow = 0;
      List<Integer> columnNumList = Lists
          .transform(exportExcelModelList, ExportExcelModel::getColSize);
      //计算最多横跨多少列
      int columnNum = columnNumList.stream().mapToInt(Integer::intValue).sum();
      // 该方法适用单sheet页，多sheet页需要把HSSFWorkbook对象拿到方法体外面
      HSSFWorkbook workbook = new HSSFWorkbook();

      // 创建工作表
      HSSFSheet sheet = workbook.createSheet(sheetName);
      //冻结窗口
      sheet.createFreezePane(1, 0, 1, 0);
      //sheet样式定义【getColumnTopStyle()/getStyle()均为自定义方法 - 在下面  - 可扩展】
      //获取列头样式对象
      HSSFCellStyle columnTitleStyle = this.getColumnTitleStyle(workbook);
      //获取列头样式对象
      HSSFCellStyle columnTopStyle = this.getColumnTopStyle(workbook);
      //单元格样式对象
      HSSFCellStyle style = this.getStyle(workbook);

      //1.大标题
      // 产生表格大标题行。操作第一行第一列第一个单元格
      HSSFRow rowm = sheet.createRow(0);
      //1.
      HSSFCell cellTitle = rowm.createCell(0);
      //设置列头单元格的值
      cellTitle.setCellValue("操作流程");
      //设置列头单元格样式
      cellTitle.setCellStyle(columnTopStyle);
      //2.
      HSSFCell cellTitle2 = rowm.createCell(1);
      //设置列头单元格的值
      cellTitle2.setCellValue(title);
      //设置列头单元格样式
      cellTitle2.setCellStyle(columnTitleStyle);

      //合并之前需要设置样式
      for (int m = 0; m < columnNum - 1; m++) {
        HSSFCell cellRowName = rowm.createCell(m + 2);
        cellRowName.setCellStyle(columnTitleStyle);
      }

      //合并单元格，从0开始。起始行号，终止行号， 起始列号，终止列号
      //加一列存储操作流程。故(columnNum - 1) 变为columnNum
      sheet.addMergedRegion(new CellRangeAddress(0, 0, 1, columnNum));

      //因为设置了大标题，跨0，1两行，所以当前行数变为2
      curRow = 1;
      //2. 列标题设置
      this.recursion(curRow, sheet, columnTopStyle, exportExcelModelList);

      //当前被占用行数curRow
      //curRow
      List<List<Object>> newDataList = new ArrayList<>();
      newDataList.add(dataList2);
      //将查询出的数据设置到sheet对应的单元格中
      //多少行
      for (int i = 0; i < newDataList.size(); i++) {

        //遍历每个对象
        //每行多少列
        List<Object> obj = newDataList.get(i);
        //创建所需的行数
        HSSFRow row = sheet.createRow(i + curRow);

        for (int j = 0; j < obj.size(); j++) {
          HSSFCell cell = null;   //设置单元格的数据类型
          //设置数字类型，由于本导出第一列不是数字，故j==0 注释
//          if (j == 0) {
////            cell = row.createCell(j, HSSFCell.CELL_TYPE_NUMERIC);
////            cell.setCellValue(i + 1);
////          }
          //第一个单元格存储操作流程
          if (j == 0) {
            HSSFCell zeroCell = row.createCell(j, HSSFCell.CELL_TYPE_STRING);
            //设置单元格的值
            zeroCell.setCellValue("结束");
            zeroCell.setCellStyle(columnTopStyle);
          }
          //其余为数字
          cell = row.createCell(j + 1, HSSFCell.CELL_TYPE_NUMERIC);
          if (!"".equals(obj.get(j)) && obj.get(j) != null) {
            //设置单元格的值
            cell.setCellValue(Integer.valueOf(obj.get(j).toString()));
          } else {
            cell.setCellValue(0);
          }
          //设置单元格样式
          cell.setCellStyle(style);
        }
      }

      //让列宽随着导出的列长自动适应
      for (int colNum = 0; colNum < columnNum + 1; colNum++) {
        int columnWidth = sheet.getColumnWidth(colNum) / 256;
        for (int rowNum = 0; rowNum < sheet.getLastRowNum(); rowNum++) {
          HSSFRow currentRow;
          //当前行未被使用过
          if (sheet.getRow(rowNum) == null) {
            currentRow = sheet.createRow(rowNum);
          } else {
            currentRow = sheet.getRow(rowNum);
          }
          if (currentRow.getCell(colNum) != null) {
            HSSFCell currentCell = currentRow.getCell(colNum);
            if (currentCell.getCellType() == HSSFCell.CELL_TYPE_STRING) {
              if (currentCell.getStringCellValue() != null) {
                int length = currentCell.getStringCellValue().getBytes().length;
                if (columnWidth < length) {
                  columnWidth = length;
                }
              }
            }
          }
        }
        if (colNum == 0) {
          sheet.setColumnWidth(colNum, (columnWidth - 2) * 256);
        } else {
          sheet.setColumnWidth(colNum, (columnWidth + 4) * 256);
        }
      }

      //适应单sheet页使用
      try {
        String fileName =
            sheetName + "-" + String.valueOf(System.currentTimeMillis()).substring(4, 13) + ".xls";
        String utf8 = new String(toUtf8String(fileName).getBytes(), "UTF-8");
        String headStr = "attachment; filename=\"" + utf8 + "\"";
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", headStr);
        OutputStream out = response.getOutputStream();
        workbook.write(out);
      } catch (IOException e) {
        e.printStackTrace();
      }

    } catch (
        Exception e) {
      e.printStackTrace();
    }

  }

  private String toUtf8String(String s) {
    StringBuffer sb = new StringBuffer();
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (c >= 0 && c <= 255) {
        sb.append(c);
      } else {
        byte[] b;
        try {
          b = Character.toString(c).getBytes("utf-8");
        } catch (Exception ex) {
          System.out.println(ex);
          b = new byte[0];
        }
        for (int j = 0; j < b.length; j++) {
          int k = b[j];
          if (k < 0) {
            k += 256;
          }
          sb.append("%" + Integer.toHexString(k).toUpperCase());
        }
      }
    }
    return sb.toString();
  }

  private void recursion(int row, HSSFSheet sheet, HSSFCellStyle columnTopStyle,
      List<ExportExcelModel> exportExcelModelList) {
    curRow++;
    //2.列标题 将列头设置到sheet的单元格中
    //初始化单元格下标
    int cellIndex = 0;
    // 在索引2的位置创建行(最顶端的行开始的第二行)
    HSSFRow rowRowName = sheet.createRow(row);

    for (int i = 0; i < exportExcelModelList.size(); i++) {
      ExportExcelModel exportExcelModel = exportExcelModelList.get(i);

      //第一个单元格存储操作流程。其余单元各存储数据
      if (i == 0) {
        //创建列头对应个数的单元格
        HSSFCell zeroCellRowName = rowRowName.createCell(cellIndex);
        cellIndex++;
        //设置列头单元格的数据类型
        zeroCellRowName.setCellType(HSSFCell.CELL_TYPE_STRING);
        HSSFRichTextString text = new HSSFRichTextString(exportExcelModel.getDescription());
        //设置列头单元格的值
        zeroCellRowName.setCellValue(text);
        //设置列头单元格样式
        zeroCellRowName.setCellStyle(columnTopStyle);

        //创建列头对应个数的单元格
        HSSFCell firstCellRowName = rowRowName.createCell(cellIndex);
        //设置列头单元格的数据类型
        firstCellRowName.setCellType(HSSFCell.CELL_TYPE_STRING);
        HSSFRichTextString text2 = new HSSFRichTextString(exportExcelModel.getName());
        //设置列头单元格的值
        firstCellRowName.setCellValue(text2);
        //设置列头单元格样式
        firstCellRowName.setCellStyle(columnTopStyle);
        //合并之前需要设置样式
        if (exportExcelModel.getColSize() > 1) {
          for (int m = 0; m < exportExcelModel.getColSize(); m++) {
            HSSFCell cellRowName = rowRowName.createCell(cellIndex + m + 1);
            cellRowName.setCellStyle(columnTopStyle);
          }
          //合并单元格，从0开始。起始行号，终止行号， 起始列号，终止列号
          //列加1，因为第一列插入了操作流程exportExcelModel.getColSize()-1 改为exportExcelModel.getColSize()
          sheet.addMergedRegion(new CellRangeAddress(row, row, 1, exportExcelModel.getColSize()));
        }

        cellIndex = cellIndex + exportExcelModel.getColSize();
      } else {
        //创建列头对应个数的单元格
        HSSFCell cellRowName = rowRowName.createCell(cellIndex);
        cellIndex++;
        //设置列头单元格的数据类型
        cellRowName.setCellType(HSSFCell.CELL_TYPE_STRING);
        HSSFRichTextString text = new HSSFRichTextString(exportExcelModel.getName());
        //设置列头单元格的值
        cellRowName.setCellValue(text);
        //设置列头单元格样式
        cellRowName.setCellStyle(columnTopStyle);
      }
    }

    if (exportExcelModelList.get(0).getChild().size() > 0) {
      recursion(row + 1, sheet, columnTopStyle, exportExcelModelList.get(0).getChild());
    }
  }

  /*
   * 列头单元格样式
   */
  private HSSFCellStyle getColumnTitleStyle(HSSFWorkbook workbook) {

    // 设置字体
    HSSFFont font = workbook.createFont();
    //设置字体大小
    font.setFontHeightInPoints((short) 11);
    //字体加粗
    font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
    //设置字体名字
    font.setFontName("Courier New");
    //设置样式;
    HSSFCellStyle style = workbook.createCellStyle();
    //设置底边框;
    style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
    //设置底边框颜色;
    style.setBottomBorderColor(HSSFColor.BLACK.index);
    //设置左边框;
    style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
    //设置左边框颜色;
    style.setLeftBorderColor(HSSFColor.BLACK.index);
    //设置右边框;
    style.setBorderRight(HSSFCellStyle.BORDER_THIN);
    //设置右边框颜色;
    style.setRightBorderColor(HSSFColor.BLACK.index);
    //设置顶边框;
    style.setBorderTop(HSSFCellStyle.BORDER_THIN);
    //设置顶边框颜色;
    style.setTopBorderColor(HSSFColor.BLACK.index);
    //在样式用应用设置的字体;
    style.setFont(font);
    //设置自动换行;
    style.setWrapText(false);
    //设置水平对齐的样式为居中对齐;
    style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
    //设置垂直对齐的样式为居中对齐;
    style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

    return style;
  }

  /*
   * 列头单元格样式
   */
  private HSSFCellStyle getColumnTopStyle(HSSFWorkbook workbook) {

    // 设置字体
    HSSFFont font = workbook.createFont();
    //设置字体大小
    font.setFontHeightInPoints((short) 11);
    //字体加粗
    font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
    //设置字体名字
    font.setFontName("Courier New");
    //设置样式;
    HSSFCellStyle style = workbook.createCellStyle();
    //设置底边框;
    style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
    //设置底边框颜色;
    style.setBottomBorderColor(HSSFColor.BLACK.index);
    //设置左边框;
    style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
    //设置左边框颜色;
    style.setLeftBorderColor(HSSFColor.BLACK.index);
    //设置右边框;
    style.setBorderRight(HSSFCellStyle.BORDER_THIN);
    //设置右边框颜色;
    style.setRightBorderColor(HSSFColor.BLACK.index);
    //设置顶边框;
    style.setBorderTop(HSSFCellStyle.BORDER_THIN);
    //设置顶边框颜色;
    style.setTopBorderColor(HSSFColor.BLACK.index);
    //在样式用应用设置的字体;
    style.setFont(font);
    //设置自动换行;
    style.setWrapText(false);
    //设置水平对齐的样式为居中对齐;
    style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
    //设置垂直对齐的样式为居中对齐;
    style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

    return style;
  }

  /*
   * 列数据信息单元格样式
   */
  private HSSFCellStyle getStyle(HSSFWorkbook workbook) {
    // 设置字体
    HSSFFont font = workbook.createFont();
    //设置字体大小
    //font.setFontHeightInPoints((short)10);
    //字体加粗
    //font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
    //设置字体名字
    font.setFontName("Courier New");
    //设置样式;
    HSSFCellStyle style = workbook.createCellStyle();
    //设置底边框;
    style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
    //设置底边框颜色;
    style.setBottomBorderColor(HSSFColor.BLACK.index);
    //设置左边框;
    style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
    //设置左边框颜色;
    style.setLeftBorderColor(HSSFColor.BLACK.index);
    //设置右边框;
    style.setBorderRight(HSSFCellStyle.BORDER_THIN);
    //设置右边框颜色;
    style.setRightBorderColor(HSSFColor.BLACK.index);
    //设置顶边框;
    style.setBorderTop(HSSFCellStyle.BORDER_THIN);
    //设置顶边框颜色;
    style.setTopBorderColor(HSSFColor.BLACK.index);
    //在样式用应用设置的字体;
    style.setFont(font);
    //设置自动换行;
    style.setWrapText(false);
    //设置水平对齐的样式为居中对齐;
    style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
    //设置垂直对齐的样式为居中对齐;
    style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

    return style;
  }
}
