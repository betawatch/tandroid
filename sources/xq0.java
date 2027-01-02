// default package

import android.app.DownloadManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class xq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public wq0 f;

    public xq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                try {
                    wq0 wq0Var = new wq0(this, new JSONObject(it.next()));
                    File file = wq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(wq0Var);
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
    }

    public static void a() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("botdownloads_" + i, 0).edit().clear().apply();
        }
        g.clear();
    }

    public static xq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        xq0 xq0Var = (xq0) hashMap.get(pair);
        if (xq0Var != null) {
            return xq0Var;
        }
        xq0 xq0Var2 = new xq0(context, i, j);
        hashMap.put(pair, xq0Var2);
        return xq0Var2;
    }

    public final void b(String str, String str2) {
        wq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
        } else {
            wq0 wq0Var = new wq0(this, str, str2);
            this.f = wq0Var;
            wq0Var.l = false;
            this.e.add(wq0Var);
            f();
            e();
        }
    }

    public final wq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wq0 wq0Var = (wq0) obj;
            if (TextUtils.equals(wq0Var.b, str) && wq0Var.h) {
                return wq0Var;
            }
        }
        return null;
    }

    public final void e() {
        jq7.f(this.b).k(jq7.Q3, new Object[0]);
    }

    public final void f() {
        int i = 0;
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botdownloads_" + this.b, 0).edit();
        edit.clear();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wq0 wq0Var = (wq0) obj;
            wq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", wq0Var.b);
                jSONObject.put("file_name", wq0Var.c);
                jSONObject.put("size", wq0Var.g);
                File file = wq0Var.d;
                jSONObject.put("path", file == null ? null : file.getAbsolutePath());
                jSONObject.put("done", wq0Var.h);
                jSONObject.put("mime", wq0Var.e);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}
