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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vma extends FrameLayout implements zu7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public jea H;
    public uma I;
    public final my3[] a;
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

    public vma(Activity activity, iwb iwbVar) {
        super(activity);
        this.a = new my3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            my3[] my3VarArr = this.a;
            if (i >= my3VarArr.length) {
                my3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                my3VarArr[i] = new my3(this, activity, iwbVar);
                addView(this.a[i], k1f.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(my3 my3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) my3Var.c;
        lf0 lf0Var = (lf0) my3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) my3Var.c).setVisibility(0);
        ((FrameLayout) my3Var.h).setVisibility(8);
        ((ImageView) my3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((qua) my3Var.d).l(str2, false);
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
        ((qua) my3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = hf4.x(photo.sizes, dv7.q5, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(webPage.photo.sizes, bm.M(40.0f), false, null, false);
            if (x != null) {
                lf0Var.setRoundRadius(bm.M(4.0f));
                lf0Var.i(1, 0L, ws5.f(x, webPage.photo), ws5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                lf0Var.setVisibility(0);
            } else {
                lf0Var.setVisibility(8);
            }
        } else {
            lf0Var.setVisibility(8);
        }
        ((LinearLayout) my3Var.b).setClickable(false);
    }

    public static void b(lf0 lf0Var, hu6 hu6Var) {
        if (hu6Var == null) {
            lf0Var.setVisibility(8);
            return;
        }
        int i = hu6Var.C;
        lf0Var.setVisibility(0);
        lf0Var.r();
        String str = hu6Var.c;
        if (str != null) {
            lf0Var.p(str, null, null);
            return;
        }
        if (hu6Var.I == null) {
            lf0Var.setImageDrawable(null);
            return;
        }
        if (hu6Var.b) {
            StringBuilder m = op9.m(i, "vthumb://", ":");
            m.append(hu6Var.I);
            lf0Var.p(m.toString(), null, null);
        } else {
            lf0Var.s(hu6Var.J, hu6Var.K, true);
            lf0Var.p("thumb://" + i + ":" + hu6Var.I, null, null);
        }
    }

    public final String c(my3 my3Var) {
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
                sb.append(kh6.M0(2131745565, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? gi3.k(i2, longValue) : gi3.r(i2, longValue));
            }
        }
        String a0 = kh6.a0(null, null, 2131745103, sb.toString());
        qua quaVar = (qua) my3Var.e;
        return (arrayList.size() > 2 || quaVar.getPaint().measureText(a0) > ((float) (quaVar.getMeasuredWidth() <= 0 ? bm.q.x - bm.M(140.0f) : quaVar.getMeasuredWidth()))) ? kh6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.y0 && this.x != null && i2 == this.c) {
            wn6 wn6Var = (wn6) objArr[0];
            for (int i3 = 0; i3 < wn6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) wn6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            uma umaVar = this.I;
                            if (umaVar != null) {
                                ((hj3) umaVar).h(0);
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
        uma umaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = bm.S.matcher(charSequence);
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
                    my3[] my3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(my3VarArr[0], webPage, str);
                    } else {
                        my3 my3Var = my3VarArr[0];
                        ((ImageView) my3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) my3Var.c).setVisibility(0);
                        ((FrameLayout) my3Var.h).setVisibility(8);
                        ((lf0) my3Var.r).setVisibility(8);
                        ((ImageView) my3Var.s).setVisibility(0);
                        ((qua) my3Var.d).l(kh6.M0(2131750425, null), false);
                        ((qua) my3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) my3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new jh7((Object) this, i2, (Object) str, (byte) 13));
                        }
                    }
                    my3 my3Var2 = my3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((qua) my3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (umaVar = this.I) == null) {
                        return;
                    }
                    ((hj3) umaVar).h(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                uma umaVar2 = this.I;
                if (umaVar2 != null) {
                    ((hj3) umaVar2).h(0);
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

    public final lf0 f(int i) {
        lf0[] lf0VarArr;
        if (this.b != 1 || (lf0VarArr = (lf0[]) this.a[0].n) == null || i < 0 || i >= lf0VarArr.length || lf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return lf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = njc.h(k5.a(i).a).e();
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
        int i3 = dv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                dv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            dv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            dv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        uma umaVar;
        h(i);
        this.d = njc.h(k5.a(i).a).e();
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
        my3[] my3VarArr = this.a;
        my3 my3Var = my3VarArr[0];
        ImageView imageView = (ImageView) my3Var.c;
        qua quaVar = (qua) my3Var.e;
        lf0[] lf0VarArr = (lf0[]) my3Var.n;
        qua quaVar2 = (qua) my3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) my3Var.c).setVisibility(0);
        ((lf0) my3Var.r).setVisibility(8);
        ((FrameLayout) my3Var.h).setVisibility(0);
        ((ImageView) my3Var.s).setVisibility(8);
        ((LinearLayout) my3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            quaVar2.l("", false);
            quaVar.l("", false);
            for (lf0 lf0Var : lf0VarArr) {
                lf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((hu6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                quaVar2.l(kh6.M0(((hu6) arrayList2.get(0)).b ? 2131745097 : 2131745108, null), false);
            } else if (i2 == 0) {
                quaVar2.l(kh6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                quaVar2.l(kh6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                quaVar2.l(kh6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            quaVar.l(c(my3Var), false);
            b(lf0VarArr[0], arrayList2.size() > 0 ? (hu6) arrayList2.get(0) : null);
            b(lf0VarArr[1], arrayList2.size() > 1 ? (hu6) arrayList2.get(1) : null);
            b(lf0VarArr[2], arrayList2.size() > 2 ? (hu6) arrayList2.get(2) : null);
        }
        my3 my3Var2 = my3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((qua) my3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (umaVar = this.I) == null) {
            return;
        }
        ((hj3) umaVar).h(b2);
    }

    public final void j() {
        jea jeaVar = this.H;
        if (jeaVar != null) {
            bm.r(jeaVar);
            this.H = null;
        }
        this.F = false;
        for (my3 my3Var : this.a) {
            qua quaVar = (qua) my3Var.e;
            quaVar.setAlpha(1.0f);
            quaVar.setScaleX(1.0f);
            quaVar.setScaleY(1.0f);
            ((qua) my3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        my3[] my3VarArr = this.a;
        my3 my3Var = my3VarArr[0];
        my3 my3Var2 = my3VarArr[1];
        my3VarArr[0] = my3Var2;
        my3VarArr[1] = my3Var;
        my3Var2.getClass();
        my3VarArr[0].setVisibility(0);
        my3VarArr[0].setScaleX(0.8f);
        my3VarArr[0].setScaleY(0.8f);
        my3VarArr[0].setAlpha(0.0f);
        my3VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = my3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t63 t63Var = t63.h;
        js8.t(translationY, t63Var, 320L);
        my3 my3Var3 = my3VarArr[1];
        my3Var3.getClass();
        my3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(t63Var).setDuration(320L).withEndAction(new jea(my3Var3, (byte) 4)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.c).b(this, dv7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.c).n(this, dv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (my3 my3Var : this.a) {
            ((LinearLayout) my3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(uma umaVar) {
        this.I = umaVar;
    }
}
