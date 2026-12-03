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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ye3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ye3(j3c j3cVar) {
        this.a = (byte) 2;
        this.c = j3cVar;
        Context context = j3cVar.a.getContext();
        CharSequence charSequence = j3cVar.h;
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
                if (!sl3.F4) {
                    sl3.F4 = true;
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
                        l79 l79Var = ((af3) this.c).d;
                        l79Var.L(o ? l79Var.e[0] - 1 : 0);
                        ((af3) this.c).e.getImageView().d();
                        int[] iArr = {(((af3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, ep9.v(3.0f, ((af3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((af3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        es7.e().k(es7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((af3) this.c).e.getImageView(), ((af3) this.c).e, new zw2((Object) this, this.b, (byte) 27));
                        break;
                    }
                    str = string;
                    boolean o2 = wtb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    l79 l79Var2 = ((af3) this.c).d;
                    l79Var2.L(o2 ? l79Var2.e[0] - 1 : 0);
                    ((af3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((af3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, ep9.v(3.0f, ((af3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((af3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    es7.e().k(es7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((af3) this.c).e.getImageView(), ((af3) this.c).e, new zw2((Object) this, this.b, (byte) 27));
                }
                break;
            case 1:
                gz6 gz6Var = (gz6) this.c;
                iz6 iz6Var = gz6Var.z.r;
                g07 g07Var = (g07) this.b;
                iz6Var.E = g07Var;
                g07Var.l();
                gz6Var.w.setVisibility(4);
                gz6Var.x.setVisibility(0);
                break;
            case 2:
                j3c j3cVar = (j3c) this.c;
                Window.Callback callback = j3cVar.k;
                if (callback != null && j3cVar.l) {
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

    public /* synthetic */ ye3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ye3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
