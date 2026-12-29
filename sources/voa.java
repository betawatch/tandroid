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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class voa extends FrameLayout implements ax7 {
    public static final /* synthetic */ int M = 0;
    public int H;
    public boolean I;
    public String J;
    public l8a K;
    public uoa L;
    public final xz3[] a;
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
    public d5d x;
    public int y;

    public voa(Activity activity, ule uleVar) {
        super(activity);
        this.a = new xz3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            xz3[] xz3VarArr = this.a;
            if (i >= xz3VarArr.length) {
                xz3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                xz3VarArr[i] = new xz3(this, activity, uleVar);
                addView(this.a[i], euh.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(xz3 xz3Var, d5d d5dVar, String str) {
        ImageView imageView = (ImageView) xz3Var.c;
        cg0 cg0Var = (cg0) xz3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) xz3Var.c).setVisibility(0);
        ((FrameLayout) xz3Var.h).setVisibility(8);
        ((ImageView) xz3Var.s).setVisibility(0);
        String str2 = d5dVar.site_name;
        if (str2 == null) {
            str2 = d5dVar.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((bwa) xz3Var.d).l(str2, false);
        String str3 = d5dVar.title;
        if (str3 == null || d5dVar.site_name == null) {
            str3 = d5dVar.description;
        }
        if (str3 == null) {
            String str4 = d5dVar.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((bwa) xz3Var.e).l(str3, false);
        TLRPC.Photo photo = d5dVar.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = pg4.y(photo.sizes, ex7.q5, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(d5dVar.photo.sizes, nm.M(40.0f), false, null, false);
            if (y != null) {
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.h(1, 0L, au5.f(y, d5dVar.photo), au5.f(y2, d5dVar.photo), d5dVar, "50_50", "50_50_b", null);
                cg0Var.setVisibility(0);
            } else {
                cg0Var.setVisibility(8);
            }
        } else {
            cg0Var.setVisibility(8);
        }
        ((LinearLayout) xz3Var.b).setClickable(false);
    }

    public static void b(cg0 cg0Var, bw6 bw6Var) {
        if (bw6Var == null) {
            cg0Var.setVisibility(8);
            return;
        }
        int i = bw6Var.C;
        cg0Var.setVisibility(0);
        cg0Var.r();
        String str = bw6Var.c;
        if (str != null) {
            cg0Var.p(str, null, null);
            return;
        }
        if (bw6Var.I == null) {
            cg0Var.setImageDrawable(null);
            return;
        }
        if (bw6Var.b) {
            StringBuilder m = mob.m(i, "vthumb://", ":");
            m.append(bw6Var.I);
            cg0Var.p(m.toString(), null, null);
        } else {
            cg0Var.s(bw6Var.J, bw6Var.K, true);
            cg0Var.p("thumb://" + i + ":" + bw6Var.I, null, null);
        }
    }

    public final String c(xz3 xz3Var) {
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
                sb.append(fj6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? gj3.k(i2, longValue) : gj3.r(i2, longValue));
            }
        }
        String a0 = fj6.a0(null, null, 2131744962, sb.toString());
        bwa bwaVar = (bwa) xz3Var.e;
        return (arrayList.size() > 2 || bwaVar.getPaint().measureText(a0) > ((float) (bwaVar.getMeasuredWidth() <= 0 ? nm.q.x - nm.M(140.0f) : bwaVar.getMeasuredWidth()))) ? fj6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(j5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.y0 && this.x != null && i2 == this.c) {
            sp6 sp6Var = (sp6) objArr[0];
            for (int i3 = 0; i3 < sp6Var.m(); i3++) {
                d5d d5dVar = (d5d) sp6Var.n(i3);
                if (d5dVar != null && d5dVar.id == this.x.id) {
                    if (d5dVar instanceof f5d) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            uoa uoaVar = this.L;
                            if (uoaVar != null) {
                                ((ik3) uoaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (d5dVar instanceof e5d) {
                        this.x = d5dVar;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, d5dVar);
                        }
                        a(this.a[0], d5dVar, str);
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
        uoa uoaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = nm.S.matcher(charSequence);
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
                    d5d d5dVar = (d5d) this.w.get(str);
                    xz3[] xz3VarArr = this.a;
                    if (d5dVar != null) {
                        this.x = d5dVar;
                        a(xz3VarArr[0], d5dVar, str);
                    } else {
                        xz3 xz3Var = xz3VarArr[0];
                        ((ImageView) xz3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) xz3Var.c).setVisibility(0);
                        ((FrameLayout) xz3Var.h).setVisibility(8);
                        ((cg0) xz3Var.r).setVisibility(8);
                        ((ImageView) xz3Var.s).setVisibility(0);
                        ((bwa) xz3Var.d).l(fj6.M0(2131750351, null), false);
                        ((bwa) xz3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) xz3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            o3e o3eVar = new o3e();
                            o3eVar.message = str;
                            int i2 = this.H + 1;
                            this.H = i2;
                            this.y = ConnectionsManager.getInstance(j5.a(this.c).a).sendRequest(o3eVar, new zi7((Object) this, i2, (Object) str, (byte) 12));
                        }
                    }
                    xz3 xz3Var2 = xz3VarArr[0];
                    String str3 = this.J;
                    if (str3 != null) {
                        ((bwa) xz3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (uoaVar = this.L) == null) {
                        return;
                    }
                    ((ik3) uoaVar).g(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                uoa uoaVar2 = this.L;
                if (uoaVar2 != null) {
                    ((ik3) uoaVar2).g(0);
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

    public final cg0 f(int i) {
        cg0[] cg0VarArr;
        if (this.b != 1 || (cg0VarArr = (cg0[]) this.a[0].n) == null || i < 0 || i >= cg0VarArr.length || cg0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return cg0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = t9f.h(j5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public d5d getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = ex7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                ex7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            ex7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            ex7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        uoa uoaVar;
        h(i);
        this.d = t9f.h(j5.a(i).a).e();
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
        xz3[] xz3VarArr = this.a;
        xz3 xz3Var = xz3VarArr[0];
        ImageView imageView = (ImageView) xz3Var.c;
        bwa bwaVar = (bwa) xz3Var.e;
        cg0[] cg0VarArr = (cg0[]) xz3Var.n;
        bwa bwaVar2 = (bwa) xz3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) xz3Var.c).setVisibility(0);
        ((cg0) xz3Var.r).setVisibility(8);
        ((FrameLayout) xz3Var.h).setVisibility(0);
        ((ImageView) xz3Var.s).setVisibility(8);
        ((LinearLayout) xz3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            bwaVar2.l("", false);
            bwaVar.l("", false);
            for (cg0 cg0Var : cg0VarArr) {
                cg0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((bw6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                bwaVar2.l(fj6.M0(((bw6) arrayList2.get(0)).b ? 2131744956 : 2131744967, null), false);
            } else if (i2 == 0) {
                bwaVar2.l(fj6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                bwaVar2.l(fj6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                bwaVar2.l(fj6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            bwaVar.l(c(xz3Var), false);
            b(cg0VarArr[0], arrayList2.size() > 0 ? (bw6) arrayList2.get(0) : null);
            b(cg0VarArr[1], arrayList2.size() > 1 ? (bw6) arrayList2.get(1) : null);
            b(cg0VarArr[2], arrayList2.size() > 2 ? (bw6) arrayList2.get(2) : null);
        }
        xz3 xz3Var2 = xz3VarArr[0];
        String str = this.J;
        if (str != null) {
            ((bwa) xz3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (uoaVar = this.L) == null) {
            return;
        }
        ((ik3) uoaVar).g(b2);
    }

    public final void j() {
        l8a l8aVar = this.K;
        if (l8aVar != null) {
            nm.r(l8aVar);
            this.K = null;
        }
        this.I = false;
        for (xz3 xz3Var : this.a) {
            bwa bwaVar = (bwa) xz3Var.e;
            bwaVar.setAlpha(1.0f);
            bwaVar.setScaleX(1.0f);
            bwaVar.setScaleY(1.0f);
            ((bwa) xz3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        xz3[] xz3VarArr = this.a;
        xz3 xz3Var = xz3VarArr[0];
        xz3 xz3Var2 = xz3VarArr[1];
        xz3VarArr[0] = xz3Var2;
        xz3VarArr[1] = xz3Var;
        xz3Var2.getClass();
        xz3VarArr[0].setVisibility(0);
        xz3VarArr[0].setScaleX(0.8f);
        xz3VarArr[0].setScaleY(0.8f);
        xz3VarArr[0].setAlpha(0.0f);
        xz3VarArr[0].setTranslationY(nm.M(20.0f));
        ViewPropertyAnimator translationY = xz3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        i63 i63Var = i63.h;
        nu8.u(translationY, i63Var, 320L);
        xz3 xz3Var3 = xz3VarArr[1];
        xz3Var3.getClass();
        xz3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-nm.M(20.0f)).setInterpolator(i63Var).setDuration(320L).withEndAction(new l8a(xz3Var3, (byte) 19)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.c).b(this, ex7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.c).n(this, ex7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (xz3 xz3Var : this.a) {
            ((LinearLayout) xz3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(uoa uoaVar) {
        this.L = uoaVar;
    }
}
