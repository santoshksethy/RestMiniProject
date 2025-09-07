package com.app.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="REST_STUDENT")
@EntityListeners(AuditingEntityListener.class)
public class StudentEntity
{
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "stu_seq",initialValue = 1000,allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	private Integer id;
	
	@NonNull
	@Column(length = 30)
	private String name;
	
	@NonNull
	@Column(length = 30)
	private String city;
	
	@NonNull
	private Double fees;
	
	@NonNull
	@ElementCollection(fetch = FetchType.EAGER) // Storing list of simple values
    @CollectionTable(name = "STUDENT_COURSES",joinColumns = @JoinColumn(name = "STUDENT_ID"))
    @Column(name = "COURSE_NAME", length = 500)
    private List<String> courses;
	
	
	// ================== AUDIT METADATA ==================

    @CreationTimestamp
    @Column(name = "CREATED_DATE", updatable = false)
    private LocalDateTime createdOn;

    @UpdateTimestamp
    @Column(name = "LAST_MODIFIED",updatable = true,insertable = false)
    private LocalDateTime lastModified;

    
    @Column(name = "CREATED_BY", updatable = false, length = 50)
    private String createdBy;


    @Column(name = "LAST_MODIFIED_BY", length = 50,insertable=false)
    private String lastModifiedBy;
    
    @Version
    @Column(name = "UPDATE_COUNT")
    private Integer updateCount;

    @Column(length=20)
    private String active_status="active";
	 

}