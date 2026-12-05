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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xe3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public xe3(x4c x4cVar) {
        this.a = (byte) 2;
        this.c = x4cVar;
        Context context = x4cVar.a.getContext();
        CharSequence charSequence = x4cVar.h;
        w8 w8Var = new w8();
        w8Var.e = TLObject.FLAG_12;
        w8Var.g = TLObject.FLAG_12;
        w8Var.l = null;
        w8Var.m = null;
        w8Var.n = false;
        w8Var.o = false;
        w8Var.p = 16;
        w8Var.i = context;
        w8Var.a = charSequence;
        this.b = w8Var;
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
                if (!rl3.F4) {
                    rl3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (lvb.O0(string) == null || lvb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (lvb.O0(string2) == null || !lvb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    kvb kvbVar = lvb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (kvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = lvb.I.o();
                        boolean z = !o;
                        kvb O0 = o ? lvb.O0(str2) : lvb.O0(str);
                        u89 u89Var = ((ze3) this.c).d;
                        u89Var.L(o ? u89Var.e[0] - 1 : 0);
                        ((ze3) this.c).e.getImageView().d();
                        int[] iArr = {(((ze3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, io9.v(3.0f, ((ze3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((ze3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        rt7.e().k(rt7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ze3) this.c).e.getImageView(), ((ze3) this.c).e, new yw2((Object) this, this.b, (byte) 27));
                        break;
                    }
                    str = string;
                    boolean o2 = lvb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    u89 u89Var2 = ((ze3) this.c).d;
                    u89Var2.L(o2 ? u89Var2.e[0] - 1 : 0);
                    ((ze3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ze3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, io9.v(3.0f, ((ze3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((ze3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    rt7.e().k(rt7.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ze3) this.c).e.getImageView(), ((ze3) this.c).e, new yw2((Object) this, this.b, (byte) 27));
                }
                break;
            case 1:
                rz6 rz6Var = (rz6) this.c;
                tz6 tz6Var = rz6Var.z.r;
                r07 r07Var = (r07) this.b;
                tz6Var.E = r07Var;
                r07Var.l();
                rz6Var.w.setVisibility(4);
                rz6Var.x.setVisibility(0);
                break;
            case 2:
                x4c x4cVar = (x4c) this.c;
                Window.Callback callback = x4cVar.k;
                if (callback != null && x4cVar.l) {
                    callback.onMenuItemSelected(0, (w8) this.b);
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
