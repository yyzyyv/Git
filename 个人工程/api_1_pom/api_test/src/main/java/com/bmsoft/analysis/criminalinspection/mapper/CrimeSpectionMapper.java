package com.bmsoft.analysis.criminalinspection.mapper;

import com.bmsoft.analysis.criminalinspection.model.CrimeSpection;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CrimeSpectionMapper {

  List<CrimeSpection> selectViewCrime();

  CrimeSpection getPkqk();

  CrimeSpection getQsqk();

  CrimeSpection getAkqkztrs1();

  CrimeSpection getAkqkztrs2();

  CrimeSpection getAkqkztrs3();

  CrimeSpection getAkqkztrs4();


  CrimeSpection getAkqkbtrs1();

  CrimeSpection getAkqkbtrs2();

  CrimeSpection getAkqkbtrs3();

  CrimeSpection getAkqkbtrs4();

  List<CrimeSpection> getGfajphqkdq();

  List<CrimeSpection> getGfajphqkay();

  List<CrimeSpection> getZchdjdqkOne();

  List<CrimeSpection> getLajdqkOne();

  List<CrimeSpection> getSpjdqkOne();


}
