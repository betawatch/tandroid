// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.Window;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wi3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public wi3(jic jicVar) {
        this.a = (byte) 2;
        this.c = jicVar;
        Context context = jicVar.a.getContext();
        CharSequence charSequence = jicVar.h;
        y8 y8Var = new y8();
        y8Var.e = TLObject.FLAG_12;
        y8Var.g = TLObject.FLAG_12;
        y8Var.l = null;
        y8Var.m = null;
        y8Var.n = false;
        y8Var.o = false;
        y8Var.p = 16;
        y8Var.i = context;
        y8Var.a = charSequence;
        this.b = y8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                if (!gq3.I4) {
                    gq3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (l8c.Q0(string) == null || l8c.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (l8c.Q0(string2) == null || !l8c.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    k8c k8cVar = l8c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (k8cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = l8c.I.o();
                        boolean z = !o;
                        k8c Q0 = o ? l8c.Q0(str2) : l8c.Q0(str);
                        vj9 vj9Var = ((yi3) this.c).d;
                        vj9Var.L(o ? vj9Var.e[0] - 1 : 0);
                        ((yi3) this.c).e.getImageView().d();
                        int[] iArr = {(((yi3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, dg9.w(3.0f, ((yi3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((yi3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        j38.e().k(j38.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((yi3) this.c).e.getImageView(), ((yi3) this.c).e, new a03((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = l8c.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    vj9 vj9Var2 = ((yi3) this.c).d;
                    vj9Var2.L(o2 ? vj9Var2.e[0] - 1 : 0);
                    ((yi3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((yi3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, dg9.w(3.0f, ((yi3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((yi3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    j38.e().k(j38.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((yi3) this.c).e.getImageView(), ((yi3) this.c).e, new a03((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                t87 t87Var = (t87) this.c;
                v87 v87Var = t87Var.z.r;
                t97 t97Var = (t97) this.b;
                v87Var.H = t97Var;
                t97Var.l();
                t87Var.w.setVisibility(4);
                t87Var.x.setVisibility(0);
                break;
            case 2:
                jic jicVar = (jic) this.c;
                Window.Callback callback = jicVar.k;
                if (callback != null && jicVar.l) {
                    callback.onMenuItemSelected(0, (y8) this.b);
                    break;
                }
                break;
            default:
                try {
                    ((Context) this.b).startActivity((Intent) this.c);
                    break;
                } catch (ActivityNotFoundException e) {
                    Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
                    return;
                }
        }
    }

    public /* synthetic */ wi3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public wi3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
