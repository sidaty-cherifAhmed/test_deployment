package com.test.test;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

	private final MessageRepository repository;

	public MessageController(MessageRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public List<Message> list() {
		return repository.findAllByOrderByIdDesc();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Message create(@RequestBody Message input) {
		String author = input.getAuthor() == null ? "" : input.getAuthor().trim();
		String content = input.getContent() == null ? "" : input.getContent().trim();
		if (author.isEmpty() || author.length() > 50 || content.isEmpty() || content.length() > 500) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "invalid input");
		}
		Message m = new Message();
		m.setAuthor(author);
		m.setContent(content);
		return repository.saveAndFlush(m);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		repository.deleteById(id);
	}
}
