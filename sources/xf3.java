// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xf3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf3 b;

    public /* synthetic */ xf3(yf3 yf3Var, byte b) {
        this.a = b;
        this.b = yf3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        yf3 yf3Var = this.b;
        synchronized (yf3Var) {
            yq5 yq5Var = (yq5) yf3Var.a.get();
            ArrayList b = yq5Var.b();
            yq5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                qb0 qb0Var = (qb0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", qb0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) qb0Var.b));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                try {
                    gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                    gZIPOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                } finally {
                }
            } finally {
            }
        }
        return byteArrayOutputStream;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return a();
            default:
                yf3 yf3Var = this.b;
                synchronized (yf3Var) {
                    ((yq5) yf3Var.a.get()).i(System.currentTimeMillis(), ((gi3) yf3Var.c.get()).a());
                }
                return null;
        }
    }
}
