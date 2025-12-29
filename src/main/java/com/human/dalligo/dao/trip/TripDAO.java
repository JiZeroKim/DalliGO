package com.human.dalligo.dao.trip;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.human.dalligo.vo.trip.ApplyListVO;
import com.human.dalligo.vo.trip.ApplyVO;
import com.human.dalligo.vo.trip.CityVO;
import com.human.dalligo.vo.trip.TripVO;
import com.human.dalligo.vo.user.*;

@Mapper
public interface TripDAO {

    // Trip
    int insertTrip(TripVO vo);
    int updateTrip(TripVO vo);
    // 게시판에 insert하기
    int insertApplication(ApplyVO vo);
    
    int insertApply(
    		@Param("userId") String userId,
            @Param("eventId") int eventId
    );
    
    TripVO selectTrip(int tripId);
    List<TripVO> selectTripsByEvent(int Id);

    // City
    List<CityVO> selectAllCities();
    CityVO selectCity(@Param("cityName") String cityName);
    
    // 중복 신청 여부 체크
    int existsApplication(
            @Param("userId") String userId,
            @Param("eventId") int eventId
    );
    // 특정 이벤트의 신청 수
    int countApplicationsByEvent(int eventId);
    
    // trip_applications 테이블에 튶플 생성시 trips테이블의 current_people를 업데이트함
    void updateCurrentPeople(@Param("eventId") int eventId, @Param("count") int count);
    
    TripVO getTripByEvent(@Param("eventId") Integer eventId);
    int incrementTripCurrentPeople(@Param("eventId") int eventId);
    int updateTripStatus(@Param("eventId") int eventId, @Param("status") String status);
    
    // 게시판을 trip_applications 테이블을 참조토록 변경
    List<ApplyListVO> selectAllApplicationsWithEvent();
    
    // 거리 업데이트 : trip객체에 distance를 같이 넘겨야 함
    TripVO getTripById(@Param("tripId") int tripId);
    
    TripVO selectTripByUserAndEvent(
    		@Param("userId") String userId, 
    		@Param("eventId") int eventId
    );
    // 이벤트 + 유저 신청건 조회
    ApplyVO selectByUserAndEvent(
            @Param("userId") String userId,
            @Param("eventId") int eventId
    );
    
    // 신청 취소
    int deleteTripApplication(
            @Param("eventId") int eventId,
            @Param("userId") String userId
    );
    // status 상태 저장
    void updateApplicationStatus(
		@Param("userId") String userId,
        @Param("eventId") int eventId,
        @Param("status") String status);

}


