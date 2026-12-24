// default package

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vga implements gt4, k5b, l5b, Continuation, l45, we, eyc, k9c, l9c, q3b, OnFailureListener, myc {
    public final /* synthetic */ byte a;

    public /* synthetic */ vga(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class k() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // l5b
    public final void b(Object obj, float f) {
        qqa qqaVar = (qqa) obj;
        qqaVar.n = f;
        qqaVar.invalidate();
    }

    @Override // l9c
    public final void d(int i, View view) {
        ((xgb) view).setColor(i);
    }

    @Override // k9c
    public final int f(View view) {
        return ((xgb) view).y;
    }

    @Override // q3b
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override // k5b
    public final float get(Object obj) {
        return ((qqa) obj).n;
    }

    @Override // q3b
    public final RecyclerView h(View view) {
        return ((ajb) view).a;
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() != 0) {
                    break;
                } else {
                    break;
                }
            default:
                if (num.intValue() != 0) {
                    break;
                } else if (num2.intValue() != 0) {
                    break;
                } else {
                    break;
                }
        }
        return String.valueOf(num2);
    }

    @Override // l45
    public final Object l(Object obj) {
        int i = jxa.S2;
        return 0;
    }

    @Override // q3b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override // gt4
    public final boolean run() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            xa0 xa0Var = (xa0) task.getResult();
            vrf vrfVar = vrf.d;
            vrfVar.F1("Crashlytics report successfully enqueued to DataTransport: " + xa0Var.b);
            File file = xa0Var.c;
            if (file.delete()) {
                vrfVar.F1("Deleted report file: " + file.getPath());
            } else {
                vrfVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 8:
                break;
            case 9:
                efVar.dismiss();
                break;
            case 10:
                efVar.dismiss();
                break;
            case 11:
                efVar.dismiss();
                break;
            case 18:
                meb.h2(new usc(6, null));
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void r(ef efVar, int i) {
    }
}
