package vn.rikkei.cinemabox.showtime;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;
import vn.rikkei.cinemabox.movie.Movie;
import vn.rikkei.cinemabox.movie.MovieRepository;

@Service
public class ShowtimeService {
    private final RoomRepository roomRepository;
    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository;

    public ShowtimeService(RoomRepository roomRepository , MovieRepository movieRepository , ShowtimeRepository showtimeRepository) {
        this.roomRepository = roomRepository;
        this.movieRepository = movieRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Transactional(readOnly = true)
    ShowtimeReponse getById(Long id){
        Showtime showtime = showtimeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy id"));
        ShowtimeReponse showtimeReponse = new ShowtimeReponse();
        showtimeReponse.setId(showtime.getId());
        showtimeReponse.setMovieTitle(showtime.getMovie().getTitle());
        showtimeReponse.setRoomName(showtime.getRoom().getName());
        showtimeReponse.setStartTime(showtime.getStartTime());
        showtimeReponse.setPrice(showtime.getPrice());
        showtimeReponse.setAvailableSeats(showtime.getAvailableSeats());

        return showtimeReponse;
    }
}
