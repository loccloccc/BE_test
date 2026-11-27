-- I3. Vé đã xác nhận của khách an.nguyen@example.com (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
SELECT  b.id , m.title ,  s.start_time , b.quantity , b.total_amount
from customers c
    join bookings b on b.customer_id = c.id
    join showtimes s on s.id = b.showtime_id
    join movies m on m.id = s.movie_id
where b.status = 'CONFIRMED' and c.email = 'an.nguyen@example.com'
order by s.start_time  asc ;
