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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xha implements wva, xva, Continuation, g05, re, obf, xme, yme, dua, OnFailureListener, wbf {
    public final /* synthetic */ byte a;

    public /* synthetic */ xha(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager e(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class l() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void p(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // yme
    public final void a(int i, View view) {
        ((g7b) view).setColor(i);
    }

    @Override // xme
    public final int b(View view) {
        return ((g7b) view).y;
    }

    @Override // xva
    public final void c(Object obj, float f) {
        zha zhaVar = (zha) obj;
        zhaVar.n = f;
        zhaVar.invalidate();
    }

    @Override // dua
    public final float g(RecyclerView recyclerView) {
        return fua.j(recyclerView);
    }

    @Override // wva
    public final float get(Object obj) {
        return ((zha) obj).n;
    }

    @Override // obf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 15:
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

    @Override // dua
    public final RecyclerView i(View view) {
        return ((i9b) view).a;
    }

    @Override // g05
    public final Object k(Object obj) {
        int i = noa.S2;
        return 0;
    }

    @Override // dua
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        y69.a(recyclerView);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            fa0 fa0Var = (fa0) task.getResult();
            d5i d5iVar = d5i.d;
            d5iVar.h("Crashlytics report successfully enqueued to DataTransport: " + fa0Var.b);
            File file = fa0Var.c;
            if (file.delete()) {
                d5iVar.h("Deleted report file: " + file.getPath());
            } else {
                d5iVar.k("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 7:
                break;
            case 8:
                zeVar.dismiss();
                break;
            case 9:
                zeVar.dismiss();
                break;
            case 10:
                zeVar.dismiss();
                break;
            case 17:
                v4b.h2(new i6f(6, null));
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }

    public /* synthetic */ xha(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void q(ze zeVar, int i) {
    }
}
