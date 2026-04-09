package com.chat.repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chat.entity.Message;

@Repository
public interface MessageRepositry extends JpaRepository<Message, Integer> {
	
	List<Message> findBySenderAndReceiver(String sender, String receiver);
	
	void deleteById(int id);

}
