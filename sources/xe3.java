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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xe3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public xe3(i3c i3cVar) {
        this.a = (byte) 2;
        this.c = i3cVar;
        Context context = i3cVar.a.getContext();
        CharSequence charSequence = i3cVar.h;
        v8 v8Var = new v8();
        v8Var.e = TLObject.FLAG_12;
        v8Var.g = TLObject.FLAG_12;
        v8Var.l = null;
        v8Var.m = null;
        v8Var.n = false;
        v8Var.o = false;
        v8Var.p = 16;
        v8Var.i = context;
        v8Var.a = charSequence;
        this.b = v8Var;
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
                if (!rl3.E4) {
                    rl3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (wtb.O0(string) == null || wtb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (wtb.O0(string2) == null || !wtb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    vtb vtbVar = wtb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (vtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = wtb.I.o();
                        boolean z = !o;
                        vtb O0 = o ? wtb.O0(str2) : wtb.O0(str);
                        k79 k79Var = ((ze3) this.c).d;
                        k79Var.L(o ? k79Var.e[0] - 1 : 0);
                        ((ze3) this.c).e.getImageView().d();
                        int[] iArr = {(((ze3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, cn9.w(3.0f, ((ze3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((ze3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        ds7.e().k(ds7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ze3) this.c).e.getImageView(), ((ze3) this.c).e, new yw2((Object) this, this.b, (byte) 27));
                        break;
                    }
                    str = string;
                    boolean o2 = wtb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    k79 k79Var2 = ((ze3) this.c).d;
                    k79Var2.L(o2 ? k79Var2.e[0] - 1 : 0);
                    ((ze3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ze3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, cn9.w(3.0f, ((ze3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((ze3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    ds7.e().k(ds7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ze3) this.c).e.getImageView(), ((ze3) this.c).e, new yw2((Object) this, this.b, (byte) 27));
                }
                break;
            case 1:
                fz6 fz6Var = (fz6) this.c;
                hz6 hz6Var = fz6Var.z.r;
                f07 f07Var = (f07) this.b;
                hz6Var.E = f07Var;
                f07Var.l();
                fz6Var.w.setVisibility(4);
                fz6Var.x.setVisibility(0);
                break;
            case 2:
                i3c i3cVar = (i3c) this.c;
                Window.Callback callback = i3cVar.k;
                if (callback != null && i3cVar.l) {
                    callback.onMenuItemSelected(0, (v8) this.b);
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

    public /* synthetic */ xe3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xe3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
