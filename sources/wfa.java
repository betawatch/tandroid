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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wfa implements et4, l4b, m4b, Continuation, j45, we, wwc, c8c, d8c, q2b, OnFailureListener, exc {
    public final /* synthetic */ byte a;

    public /* synthetic */ wfa(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager e(Object obj) {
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

    @Override // d8c
    public final void a(int i, View view) {
        ((yfb) view).setColor(i);
    }

    @Override // m4b
    public final void b(Object obj, float f) {
        qpa qpaVar = (qpa) obj;
        qpaVar.n = f;
        qpaVar.invalidate();
    }

    @Override // c8c
    public final int d(View view) {
        return ((yfb) view).y;
    }

    @Override // q2b
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override // l4b
    public final float get(Object obj) {
        return ((qpa) obj).n;
    }

    @Override // q2b
    public final RecyclerView h(View view) {
        return ((bib) view).a;
    }

    @Override // wwc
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

    @Override // j45
    public final Object l(Object obj) {
        int i = jwa.S2;
        return 0;
    }

    @Override // q2b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override // et4
    public final boolean run() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            xa0 xa0Var = (xa0) task.getResult();
            mqf mqfVar = mqf.d;
            mqfVar.E1("Crashlytics report successfully enqueued to DataTransport: " + xa0Var.b);
            File file = xa0Var.c;
            if (file.delete()) {
                mqfVar.E1("Deleted report file: " + file.getPath());
            } else {
                mqfVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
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
                ndb.h2(new lrc(6, null));
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    public /* synthetic */ wfa(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void r(ef efVar, int i) {
    }
}
