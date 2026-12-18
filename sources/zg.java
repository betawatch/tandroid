// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements q48, xj0, svc, wd, OnFailureListener, i47 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zg(int i, s48 s48Var, gj gjVar, hj hjVar, TextView textView) {
        this.a = i;
        this.b = s48Var;
        this.c = gjVar;
        this.d = hjVar;
        this.e = textView;
    }

    @Override // xj0
    public final void b(bk0 bk0Var, List list) {
        cm.f3(new ru((dt6) this.b, (String) this.c, bk0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // i47
    public final void c(String str, ArrayList arrayList) {
        gxb gxbVar = (gxb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == gxbVar.O) {
            gxbVar.M = (byte) 1;
            gxbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h47 h47Var = (h47) obj;
                if (!hashSet.contains(h47Var.a)) {
                    hashSet.add(h47Var.a);
                    arrayList2.add(h47Var);
                }
            }
            if (arrayList2.isEmpty()) {
                gxbVar.x = null;
                gxbVar.y = true;
                gxbVar.f();
                return;
            }
            gxbVar.y = false;
            gxbVar.w = false;
            gxbVar.b();
            ylb ylbVar = gxbVar.d;
            if (ylbVar != null) {
                ylbVar.setVisibility(0);
            }
            gxbVar.d0 = cm.M(10.0f);
            gxbVar.x = arrayList;
            gxbVar.e0 = 0;
            gxbVar.f0 = Integer.valueOf(str2.length());
            ylb ylbVar2 = gxbVar.d;
            if (ylbVar2 != null) {
                ylbVar2.invalidate();
            }
            w92 w92Var = gxbVar.f;
            if (w92Var != null) {
                w92Var.f();
            }
        }
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        s48 s48Var2 = (s48) this.b;
        gj gjVar = (gj) this.c;
        hj hjVar = (hj) this.d;
        TextView textView = (TextView) this.e;
        ek.g(null, null, 0L, this.a, 3, s48Var2, gjVar, hjVar);
        ek.e(textView, s48Var2, gjVar, hjVar);
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        mxa mxaVar = (mxa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        f6c f6cVar = (f6c) this.e;
        View view = (View) obj;
        qeb qebVar = mxaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || mxaVar.T) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= qebVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) qebVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) qebVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = gl3.q(ep7.s1(i3).b2(mxaVar.c));
        boolean h = qebVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        y56 K = y56.K(eVar, view);
        K.Z(new o99(mxaVar));
        byte b = 2;
        K.l(R.drawable.menu_gift_add, on6.M0(2131750163, null), new g99(mxaVar, b), h);
        K.l(R.drawable.msg_share, on6.M0(2131750159, null), new ru(mxaVar, i3, q, tL_starGiftCollection, context, f6cVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, on6.M0(2131750161, null), new k39(mxaVar, tL_starGiftCollection, (byte) 19), h);
        K.l(R.drawable.tabs_reorder, on6.M0(2131750160, null), new g99(mxaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new e59(mxaVar, i, tL_starGiftCollection, b), on6.M0(2131750162, null), h, true);
        mxaVar.N = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        dlb dlbVar = (dlb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        np8 np8Var = (np8) this.d;
        l81 l81Var = (l81) this.e;
        dlbVar.y = false;
        pj4.g(exc, true);
        if ((exc instanceof us7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && dlbVar.isAttachedToWindow()) {
            cm.g3(new qta((Object) dlbVar, (Object) bitmap, i, (Object) np8Var, (byte) 8), 2000L);
        } else {
            l81Var.a(new ArrayList());
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        ubb ubbVar = (ubb) this.b;
        Context context = (Context) this.c;
        f6c f6cVar = (f6c) this.d;
        rvc rvcVar = (rvc) this.e;
        ru0 ru0Var = ubbVar.k;
        kk kkVar = kk.b;
        if (ru0Var != null && ubbVar.t == kkVar) {
            eeVar.dismiss();
            ubbVar.k.run();
            return;
        }
        sbb sbbVar = (sbb) ubbVar.r.get(ubbVar.t);
        if (sbbVar != null) {
            jk jkVar = sbbVar.c;
            afb u = afb.u(this.a, ubbVar.t);
            jk m = u.e ? jk.m(u.m()) : null;
            if (m == null || jkVar.b <= m.b) {
                k21 k21Var = ubbVar.o;
                if (k21Var != null) {
                    k21Var.a(false);
                    ubbVar.o = null;
                }
                rvcVar.a(sbbVar, eeVar.h(i, true, true));
                return;
            }
            kk kkVar2 = ubbVar.t;
            if (kkVar2 == kk.a) {
                new ugb(context, f6cVar, jkVar.a(), 14, null, null, 0L).show();
            } else if (kkVar2 == kkVar) {
                new b0c(context, f6cVar, jkVar, null).show();
            }
        }
    }

    public /* synthetic */ zg(dt6 dt6Var, String str, String str2, String str3, int i) {
        this.b = dt6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ zg(dlb dlbVar, Bitmap bitmap, int i, np8 np8Var, l81 l81Var) {
        this.b = dlbVar;
        this.c = bitmap;
        this.a = i;
        this.d = np8Var;
        this.e = l81Var;
    }

    public /* synthetic */ zg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
