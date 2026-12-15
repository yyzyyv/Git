package com.bmsoft.analysis.wjztoncase.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.util.CellRangeAddress;


public class ExportExcelUtils {

  //显示的导出表的标题
  private String title;
  //显示的导出表的标题
  private String sheetName;
  //导出表的列名
  private String[] rowName;
  private List<String> wordList;
  private Integer size;
  private List<List<String>> list;
  //从数据库查询的数据
  private List<Object[]> dataList = new ArrayList<Object[]>();

  private HttpServletResponse response;

  private HSSFWorkbook workbook;

  //构造方法，传入要导出的数据
  public ExportExcelUtils(HSSFWorkbook workbook, String title, String sheetName,
      List<List<String>> list, Integer size, HttpServletResponse response) {
    this.list = list;
    this.size = size;
    this.title = title;
    this.sheetName = sheetName;
    this.response = response;
    this.workbook = workbook;
  }

  //构造方法，传入要导出的数据
  public ExportExcelUtils(HSSFWorkbook workbook, String title, String sheetName, String[] rowName,
      List<Object[]> dataList, HttpServletResponse response) {
    this.dataList = dataList;
    this.rowName = rowName;
    this.title = title;
    this.sheetName = sheetName;
    this.response = response;
    this.workbook = workbook;
  }

  /*
   * 导出数据
   * */
  public void export() throws Exception {
    try {

      HSSFSheet sheet = workbook.createSheet(sheetName);                  // 创建工作表
      sheet.createFreezePane(1, 2, 1, 2);
      // 产生表格标题行
      HSSFRow rowm = sheet.createRow(0);
      rowm.setHeightInPoints(40);
      HSSFCell cellTiltle = rowm.createCell(0);
      sheet.addMergedRegion(new CellRangeAddress(0, 1, 0, (0)));
      //sheet样式定义【getColumnTopStyle()/getStyle()均为自定义方法 - 在下面  - 可扩展】
      HSSFCellStyle columnTopStyle = this.getColumnTopStyle(workbook);//获取列头样式对象
      HSSFCellStyle style = this.getStyle(workbook);                  //单元格样式对象

      HSSFRow rowm1 = sheet.createRow(0);
      rowm1.setHeightInPoints(40);
      HSSFCell cellTiltle1 = rowm1.createCell(1);

      Map<Integer, Integer> map = new HashMap<>();
      int i = list.size();
      int listSize = list.size();
      int a = 0;
      int loopNum = 0;
      for (int j = listSize - 1; j >= 0; j--) {

        HSSFRow row = sheet.createRow(i + 1);
        row.setHeightInPoints(25);
        i--;
        List<String> s = list.get(j);

        if (j == listSize - 2) {
          for (int sj = 0; sj < s.size(); sj++) {
            map.put(sj, s.get(sj).getBytes().length);
          }
          loopNum = s.size();
        } else {
          for (int sj = 2; sj < s.size(); sj++) {
            map.put(loopNum, s.get(sj).getBytes().length);
            loopNum++;
          }
        }

        int colNum = 1;
        if (j < listSize - 1) {
          List<String> s1 = list.get(j + 1);
          colNum = s1.size() - 1;
        }
        int num = 0;
        for (int n = 0; n < s.size(); n++) {
          String data = s.get(n);
          HSSFCell cell = null;   //设置单元格的数据类型
          if (j >= listSize - 2) {
            cell = row.createCell(n, HSSFCell.CELL_TYPE_STRING);
            cell.setCellValue(data);
            cell.setCellStyle(style);
          } else {
            if (n == 1) {
              colNum += a;
              cell = row.createCell(1, HSSFCell.CELL_TYPE_STRING);
              cell.setCellValue(data);
              cell.setCellStyle(style);
              for (int b = 2; b <= colNum; b++) {
                cell = row.createCell(b, HSSFCell.CELL_TYPE_STRING);
                cell.setCellStyle(style);
              }
              sheet.addMergedRegion(new CellRangeAddress(i + 2, i + 2, 1, colNum));
              num += colNum;
              a = colNum - 1;
            } else {
              int length = data.getBytes().length;
              sheet.setColumnWidth(num, length);
              cell = row.createCell(num, HSSFCell.CELL_TYPE_STRING);
              cell.setCellValue(data);
              cell.setCellStyle(style);
              num++;
            }
          }
        }
        if (j == 0) {
          a = a + s.size() - 1;
        }
      }
      cellTiltle.setCellStyle(columnTopStyle);
      cellTiltle.setCellValue("操作流程");
      sheet.addMergedRegion(new CellRangeAddress(0, 1, 1, (a)));
      cellTiltle1.setCellStyle(columnTopStyle);
      cellTiltle1.setCellValue("数据展示区");
//      让列宽随着导出的列长自动适应
      for (int colNum = 0; colNum < loopNum; colNum++) {
        sheet.setColumnWidth(colNum, (map.get(colNum) + 4) * 256);

      }

    } catch (Exception e) {
      e.printStackTrace();
    }

  }

  /*
   * 列头单元格样式
   */
  public HSSFCellStyle getColumnTopStyle(HSSFWorkbook workbook) {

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
  public HSSFCellStyle getStyle(HSSFWorkbook workbook) {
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
