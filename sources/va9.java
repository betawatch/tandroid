// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class va9 extends sdb implements bt4 {
    public byte a;
    public final /* synthetic */ wa9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ zi1 d;
    public final /* synthetic */ d73 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va9(wa9 wa9Var, Map map, zi1 zi1Var, d73 d73Var, iw2 iw2Var) {
        super(2, iw2Var);
        this.b = wa9Var;
        this.c = map;
        this.d = zi1Var;
        this.e = d73Var;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new va9(this.b, this.c, this.d, this.e, iw2Var);
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        return ((va9) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        egf egfVar = egf.a;
        d73 d73Var = this.e;
        dx2 dx2Var = dx2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            d73Var.invoke(message, this);
            if (egfVar == dx2Var) {
            }
        }
        if (b == 0) {
            d8i.b(obj);
            URLConnection openConnection = this.b.a().openConnection();
            openConnection.getClass();
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry entry : this.c.entrySet()) {
                httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                bufferedReader.close();
                inputStream.close();
                JSONObject jSONObject = new JSONObject(sb.toString());
                zi1 zi1Var = this.d;
                this.a = (byte) 1;
                if (zi1Var.invoke(jSONObject, this) == dx2Var) {
                    return dx2Var;
                }
            } else {
                this.a = (byte) 2;
                d73Var.invoke("Bad response code: " + responseCode, this);
                if (egfVar == dx2Var) {
                    return dx2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            d8i.b(obj);
        } else {
            if (b != 3) {
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d8i.b(obj);
        }
        return egfVar;
    }
}
