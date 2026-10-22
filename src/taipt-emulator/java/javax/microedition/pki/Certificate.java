package javax.microedition.pki;

public interface Certificate {
   String getIssuer();

   String getSubject();

   String getType();

   String getSerialNumber();

   long getNotAfter();

   String getVersion();

   String getSigAlgName();

   long getNotBefore();
}
