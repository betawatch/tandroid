// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zla extends FrameLayout implements ut7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public lx9 H;
    public yla I;
    public final iy3[] a;
    public byte b;
    public int c;
    public long d;
    public ArrayList e;
    public final ArrayList f;
    public boolean h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final HashMap w;
    public TLRPC.WebPage x;
    public int y;

    public zla(Activity activity, nvb nvbVar) {
        super(activity);
        this.a = new iy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            iy3[] iy3VarArr = this.a;
            if (i >= iy3VarArr.length) {
                iy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                iy3VarArr[i] = new iy3(this, activity, nvbVar);
                addView(this.a[i], n0f.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(iy3 iy3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) iy3Var.c;
        gf0 gf0Var = (gf0) iy3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) iy3Var.c).setVisibility(0);
        ((FrameLayout) iy3Var.h).setVisibility(8);
        ((ImageView) iy3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((tta) iy3Var.d).l(str2, false);
        String str3 = webPage.title;
        if (str3 == null || webPage.site_name == null) {
            str3 = webPage.description;
        }
        if (str3 == null) {
            String str4 = webPage.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((tta) iy3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = df4.x(photo.sizes, yt7.q5, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(webPage.photo.sizes, ul.M(40.0f), false, null, false);
            if (x != null) {
                gf0Var.setRoundRadius(ul.M(4.0f));
                gf0Var.i(1, 0L, sr5.f(x, webPage.photo), sr5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                gf0Var.setVisibility(0);
            } else {
                gf0Var.setVisibility(8);
            }
        } else {
            gf0Var.setVisibility(8);
        }
        ((LinearLayout) iy3Var.b).setClickable(false);
    }

    public static void b(gf0 gf0Var, ct6 ct6Var) {
        if (ct6Var == null) {
            gf0Var.setVisibility(8);
            return;
        }
        int i = ct6Var.C;
        gf0Var.setVisibility(0);
        gf0Var.r();
        String str = ct6Var.c;
        if (str != null) {
            gf0Var.p(str, null, null);
            return;
        }
        if (ct6Var.I == null) {
            gf0Var.setImageDrawable(null);
            return;
        }
        if (ct6Var.b) {
            StringBuilder m = to9.m(i, "vthumb://", ":");
            m.append(ct6Var.I);
            gf0Var.p(m.toString(), null, null);
        } else {
            gf0Var.s(ct6Var.J, ct6Var.K, true);
            gf0Var.p("thumb://" + i + ":" + ct6Var.I, null, null);
        }
    }

    public final String c(iy3 iy3Var) {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == this.d) {
                sb.append(fg6.M0(2131745574, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? ai3.k(i2, longValue) : ai3.r(i2, longValue));
            }
        }
        String a0 = fg6.a0(null, null, 2131745112, sb.toString());
        tta ttaVar = (tta) iy3Var.e;
        return (arrayList.size() > 2 || ttaVar.getPaint().measureText(a0) > ((float) (ttaVar.getMeasuredWidth() <= 0 ? ul.q.x - ul.M(140.0f) : ttaVar.getMeasuredWidth()))) ? fg6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.y0 && this.x != null && i2 == this.c) {
            qm6 qm6Var = (qm6) objArr[0];
            for (int i3 = 0; i3 < qm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) qm6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            yla ylaVar = this.I;
                            if (ylaVar != null) {
                                ((cj3) ylaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (webPage instanceof TLRPC.TL_webPage) {
                        this.x = webPage;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, webPage);
                        }
                        a(this.a[0], webPage, str);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(CharSequence charSequence, boolean z) {
        ArrayList arrayList;
        yla ylaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = ul.S.matcher(charSequence);
                arrayList = null;
                while (matcher.find()) {
                    try {
                        if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
            ArrayList arrayList2 = this.s;
            if (!z) {
                if (arrayList != null) {
                    if (arrayList.size() == arrayList2.size()) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) arrayList2.get(i))) {
                            }
                        }
                        z2 = true;
                    }
                    z2 = false;
                    break;
                }
                z2 = arrayList2.isEmpty();
                if (z2) {
                    return;
                }
            }
            arrayList2.clear();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    String str = TextUtils.join(" ", arrayList).toString();
                    if (!this.n) {
                        String str2 = this.r;
                        if (str2 != null && str2.equals(str)) {
                            return;
                        }
                        this.n = true;
                        this.r = null;
                    }
                    byte b = this.b;
                    boolean z3 = (b == 2 || b == 0) ? false : true;
                    if (b != 2) {
                        this.b = (byte) 2;
                    }
                    if (z3) {
                        k();
                    }
                    TLRPC.WebPage webPage = (TLRPC.WebPage) this.w.get(str);
                    iy3[] iy3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(iy3VarArr[0], webPage, str);
                    } else {
                        iy3 iy3Var = iy3VarArr[0];
                        ((ImageView) iy3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) iy3Var.c).setVisibility(0);
                        ((FrameLayout) iy3Var.h).setVisibility(8);
                        ((gf0) iy3Var.r).setVisibility(8);
                        ((ImageView) iy3Var.s).setVisibility(0);
                        ((tta) iy3Var.d).l(fg6.M0(2131750425, null), false);
                        ((tta) iy3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) iy3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new dg7((Object) this, i2, (Object) str, (byte) 13));
                        }
                    }
                    iy3 iy3Var2 = iy3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((tta) iy3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (ylaVar = this.I) == null) {
                        return;
                    }
                    ((cj3) ylaVar).g(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                yla ylaVar2 = this.I;
                if (ylaVar2 != null) {
                    ((cj3) ylaVar2).g(0);
                    return;
                }
                return;
            }
            return;
        }
        arrayList = null;
        ArrayList arrayList22 = this.s;
        if (!z) {
        }
        arrayList22.clear();
        if (arrayList != null) {
        }
        d();
        this.x = null;
        if (this.b == 0) {
        }
    }

    public final gf0 f(int i) {
        gf0[] gf0VarArr;
        if (this.b != 1 || (gf0VarArr = (gf0[]) this.a[0].n) == null || i < 0 || i >= gf0VarArr.length || gf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return gf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = uic.h(k5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public TLRPC.WebPage getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = yt7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                yt7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            yt7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            yt7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        yla ylaVar;
        h(i);
        this.d = uic.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        this.x = null;
        d();
        this.s.clear();
        byte b = this.b;
        boolean z = (b == 1 || b == 0) ? false : true;
        this.b = (byte) 1;
        if (z) {
            k();
        }
        iy3[] iy3VarArr = this.a;
        iy3 iy3Var = iy3VarArr[0];
        ImageView imageView = (ImageView) iy3Var.c;
        tta ttaVar = (tta) iy3Var.e;
        gf0[] gf0VarArr = (gf0[]) iy3Var.n;
        tta ttaVar2 = (tta) iy3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) iy3Var.c).setVisibility(0);
        ((gf0) iy3Var.r).setVisibility(8);
        ((FrameLayout) iy3Var.h).setVisibility(0);
        ((ImageView) iy3Var.s).setVisibility(8);
        ((LinearLayout) iy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            ttaVar2.l("", false);
            ttaVar.l("", false);
            for (gf0 gf0Var : gf0VarArr) {
                gf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((ct6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                ttaVar2.l(fg6.M0(((ct6) arrayList2.get(0)).b ? 2131745106 : 2131745117, null), false);
            } else if (i2 == 0) {
                ttaVar2.l(fg6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                ttaVar2.l(fg6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                ttaVar2.l(fg6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            ttaVar.l(c(iy3Var), false);
            b(gf0VarArr[0], arrayList2.size() > 0 ? (ct6) arrayList2.get(0) : null);
            b(gf0VarArr[1], arrayList2.size() > 1 ? (ct6) arrayList2.get(1) : null);
            b(gf0VarArr[2], arrayList2.size() > 2 ? (ct6) arrayList2.get(2) : null);
        }
        iy3 iy3Var2 = iy3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((tta) iy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (ylaVar = this.I) == null) {
            return;
        }
        ((cj3) ylaVar).g(b2);
    }

    public final void j() {
        lx9 lx9Var = this.H;
        if (lx9Var != null) {
            ul.r(lx9Var);
            this.H = null;
        }
        this.F = false;
        for (iy3 iy3Var : this.a) {
            tta ttaVar = (tta) iy3Var.e;
            ttaVar.setAlpha(1.0f);
            ttaVar.setScaleX(1.0f);
            ttaVar.setScaleY(1.0f);
            ((tta) iy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        iy3[] iy3VarArr = this.a;
        iy3 iy3Var = iy3VarArr[0];
        iy3 iy3Var2 = iy3VarArr[1];
        iy3VarArr[0] = iy3Var2;
        iy3VarArr[1] = iy3Var;
        iy3Var2.getClass();
        iy3VarArr[0].setVisibility(0);
        iy3VarArr[0].setScaleX(0.8f);
        iy3VarArr[0].setScaleY(0.8f);
        iy3VarArr[0].setAlpha(0.0f);
        iy3VarArr[0].setTranslationY(ul.M(20.0f));
        ViewPropertyAnimator translationY = iy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        n63 n63Var = n63.h;
        er8.t(translationY, n63Var, 320L);
        iy3 iy3Var3 = iy3VarArr[1];
        iy3Var3.getClass();
        iy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-ul.M(20.0f)).setInterpolator(n63Var).setDuration(320L).withEndAction(new lx9(iy3Var3, (byte) 28)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.c).b(this, yt7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.c).n(this, yt7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (iy3 iy3Var : this.a) {
            ((LinearLayout) iy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(yla ylaVar) {
        this.I = ylaVar;
    }
}
