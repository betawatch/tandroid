// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zfg implements iia, s9, OnSuccessListener, j7g, OnCompleteListener {
    public Object a;

    public /* synthetic */ zfg(Object obj) {
        this.a = obj;
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void B(gha ghaVar) {
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void C(gha ghaVar, boolean z) {
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void D(gha ghaVar, int i) {
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void S(gha ghaVar, int i) {
    }

    @Override // iia
    public final void g(gha ghaVar, int i) {
        el6 el6Var = dgg.i;
        el6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        dgg dggVar = (dgg) this.a;
        byte b = dggVar.e;
        if (b != 0) {
            if (dggVar.h != null) {
                el6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), dggVar.h);
                Iterator it = new HashSet(dggVar.b).iterator();
                while (it.hasNext()) {
                    zoh zohVar = (zoh) it.next();
                    byte b2 = dggVar.e;
                    switch (zohVar.a) {
                        case 0:
                            fuh.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            fuh fuhVar = (fuh) zohVar.b;
                            fuhVar.c();
                            z5i b3 = fuhVar.c.b(fuhVar.g);
                            n5i m = o5i.m(b3.d());
                            m.c();
                            o5i.v((o5i) m.b, b2);
                            b3.e((o5i) m.a());
                            fuhVar.a.a((b6i) b3.a(), yv7.H3);
                            fuhVar.i = false;
                            fuhVar.g = null;
                            break;
                    }
                }
            } else {
                el6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            el6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (dggVar.e == 2) {
            return;
        }
        dggVar.c();
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void k(gha ghaVar) {
    }

    @Override // j7g
    public final void l(Bitmap bitmap) {
        el6 el6Var = kii.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) ss6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((kii) this.a).e(0, bitmap2);
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void l0(gha ghaVar, String str) {
    }

    @Override // iia
    public final void o0(gha ghaVar, String str) {
        sz6 sz6Var;
        el6 el6Var = dgg.i;
        dgg dggVar = (dgg) this.a;
        byte b = 1;
        el6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(dggVar.e));
        if (dggVar.a.H && dggVar.e == 2) {
            if (dggVar.h == null) {
                el6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ai9 a = dggVar.a();
                if (a == null) {
                    el6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    el6Var.b("resume SessionState to current session", new Object[0]);
                    nia niaVar = dggVar.h;
                    if (niaVar != null && (sz6Var = niaVar.a) != null) {
                        ai9.k.b("resume SessionState", new Object[0]);
                        dvh.e("Must be called from the main thread.");
                        if (a.w()) {
                            ai9.x(new xbg(a, sz6Var, b));
                        } else {
                            ai9.t();
                        }
                    }
                }
            }
        }
        dggVar.c();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        cf1.h((cf1) ((d8g) this.a).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        k7i k7iVar;
        m3i b;
        ye1 ye1Var = (ye1) this.a;
        Bundle bundle = (Bundle) obj;
        if (j8h.j) {
            Context context = ye1Var.a;
            hf4 hf4Var = ye1Var.f;
            j8h j8hVar = new j8h(context, hf4Var, ye1Var.c, ye1Var.j, ye1Var.g);
            int i = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (!z) {
                    return;
                }
                i = 0;
                z = true;
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String q = rh4.q(packageName, ".client_cast_analytics_data");
            j8hVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            p0f.b(context);
            j8hVar.g = p0f.a().c(j71.e).a("CAST_SENDER_SDK", new v64("proto"), chi.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                j8hVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                xee b2 = yee.b();
                b2.a = new qlf(hf4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new sc4[]{bhg.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = hf4Var.e(0, b2.a());
                iii iiiVar = new iii();
                iiiVar.b = j8hVar;
                iiiVar.c = packageName;
                iiiVar.a = i;
                iiiVar.d = sharedPreferences;
                e.addOnSuccessListener(iiiVar);
            }
            if (z) {
                dvh.h(sharedPreferences);
                el6 el6Var = k7i.i;
                synchronized (k7i.class) {
                    k7iVar = k7i.k;
                    if (k7iVar == null) {
                        k7iVar = new k7i(sharedPreferences, j8hVar, packageName);
                        k7i.k = k7iVar;
                    }
                }
                String str = k7iVar.c;
                SharedPreferences sharedPreferences2 = k7iVar.b;
                HashSet hashSet = k7iVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = k7iVar.g;
                hashSet2.clear();
                k7iVar.h = 0L;
                String str2 = k7i.j;
                if (str2.equals(string) && str.equals(string2)) {
                    k7iVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                m3i b3 = k7i.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = k7i.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    k7iVar.c(hashSet3);
                    k7iVar.e.post(k7iVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    k7iVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                k7i.a(m3i.h);
            }
        }
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void s(gha ghaVar, int i) {
    }

    @Override // s9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = djg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            djg.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }
}
