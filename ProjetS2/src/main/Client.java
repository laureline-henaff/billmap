package main;

//import java.util.Collection;

import java.util.Collection;

public class Client
{
	private static int numID=0;
	private int numClient;
	private String nomClient;
	private String adresse;
	private String mail;
	private String telephone;
	private Collection<Billboard> collec;
	public Client(String nom,String adr, String mal,String tel)
	{
		this.numID++;
		this.adresse=adr;
		this.mail=mal;
		this.nomClient=nom;
		this.telephone=tel;
		this.numClient=this.numID;
	}
	public int getNumClient() {
		return numClient;
	}
	public void setNumClient(int numClient) {
		this.numClient = numClient;
	}
	public String getNomClient() {
		return nomClient;
	}
	public void setNomClient(String nomClient) {
		this.nomClient = nomClient;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getTelephone() {
		return telephone;
	}
	public Collection<Billboard> getCollec() {
		return collec;
	}
	public void setCollec(Collection<Billboard> collec) {
		this.collec = collec;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	
}
