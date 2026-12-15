// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w7f {
    public static final cl6 j = new cl6("ApplicationAnalytics", null);
    public final zle a;
    public final kmd b;
    public final wff c;
    public final SharedPreferences f;
    public fcf g;
    public af1 h;
    public boolean i;
    public final bi9 e = new bi9(Looper.getMainLooper(), (byte) 3);
    public final v3e d = new v3e((Object) this, (byte) 2);

    public w7f(SharedPreferences sharedPreferences, zle zleVar, kmd kmdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = zleVar;
        this.b = kmdVar;
        this.c = new wff(str, bundle);
    }

    public static void a(w7f w7fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        w7fVar.c();
        w7fVar.a.a(w7fVar.c.a(w7fVar.g, i), sv7.E3);
        w7fVar.e.removeCallbacks(w7fVar.d);
        if (w7fVar.i) {
            return;
        }
        w7fVar.g = null;
    }

    public static void b(w7f w7fVar) {
        fcf fcfVar = w7fVar.g;
        SharedPreferences sharedPreferences = w7fVar.f;
        fcfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        fcf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", fcfVar.b);
        edit.putString("receiver_metrics_id", fcfVar.c);
        edit.putLong("analytics_session_id", fcfVar.d);
        edit.putInt("event_sequence_number", fcfVar.e);
        edit.putString("receiver_session_id", fcfVar.f);
        edit.putInt("device_capabilities", fcfVar.g);
        edit.putString("device_model_name", fcfVar.h);
        edit.putInt("analytics_session_start_type", fcfVar.j);
        edit.putBoolean("is_output_switcher_enabled", fcfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        fcf fcfVar;
        if (!f()) {
            cl6 cl6Var = j;
            Log.w(cl6Var.a, cl6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
            d();
            return;
        }
        af1 af1Var = this.h;
        if (af1Var != null) {
            l7f.e("Must be called from the main thread.");
            castDevice = af1Var.k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = castDevice.x;
            if (!TextUtils.equals(this.g.c, str) && (fcfVar = this.g) != null) {
                fcfVar.c = str;
                fcfVar.g = castDevice.r;
                fcfVar.h = castDevice.e;
            }
        }
        l7f.h(this.g);
    }

    public final void d() {
        CastDevice castDevice;
        fcf fcfVar;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        fcf fcfVar2 = new fcf(this.b);
        fcf.l++;
        this.g = fcfVar2;
        af1 af1Var = this.h;
        fcfVar2.i = af1Var != null && af1Var.g.f;
        cl6 cl6Var = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        l7f.h(we1Var);
        l7f.e("Must be called from the main thread.");
        fcfVar2.b = we1Var.e.a;
        af1 af1Var2 = this.h;
        if (af1Var2 == null) {
            castDevice = null;
        } else {
            l7f.e("Must be called from the main thread.");
            castDevice = af1Var2.k;
        }
        if (castDevice != null && (fcfVar = this.g) != null) {
            fcfVar.c = castDevice.x;
            fcfVar.g = castDevice.r;
            fcfVar.h = castDevice.e;
        }
        fcf fcfVar3 = this.g;
        l7f.h(fcfVar3);
        af1 af1Var3 = this.h;
        fcfVar3.j = af1Var3 != null ? af1Var3.e() : 0;
        l7f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        cl6 cl6Var = j;
        if (this.g == null) {
            cl6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        cl6 cl6Var2 = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        l7f.h(we1Var);
        l7f.e("Must be called from the main thread.");
        String str2 = we1Var.e.a;
        if (str2 == null || (str = this.g.b) == null || !TextUtils.equals(str, str2)) {
            cl6Var.b("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        l7f.h(this.g);
        return true;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        l7f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
