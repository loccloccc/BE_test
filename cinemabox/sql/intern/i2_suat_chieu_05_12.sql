-- I2. Suất chiếu ngày 05/12/2026 còn từ 20 ghế (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
select m.title , r.name , s.start_time , s.available_seats
from showtimes s
join movies m on s.movie_id = m.id
join rooms r on s.room_id = r.id
where s.start_time >= '2026-12-05 00:00:00' and s.START_TIME < '2026-12-06 00:00:00'
order by s.START_TIME asc , r.NAME asc ;
