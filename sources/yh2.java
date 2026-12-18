// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yh2 extends jz0 implements r18 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final ko B1;
    public final ko C1;
    public final TextView D1;
    public xh2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public l9c J1;
    public float K1;
    public ValueAnimator L1;
    public qr5 M1;
    public boolean N1;
    public a54 O1;
    public e P1;
    public d42 Q1;
    public gfa R1;
    public ko S1;
    public boolean T1;
    public mq2 U1;
    public boolean V1;
    public boolean W1;
    public TL_stories.TL_premium_boostsStatus X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final af0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final wh2 p1;
    public final xw1 q1;
    public final a54 r1;
    public final boolean s1;
    public final zw1 t1;
    public final bn9 u1;
    public final ug6 v1;
    public final js4 w1;
    public final bi9 x1;
    public final ik1 y1;
    public final th2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh2(zw1 zw1Var, xw1 xw1Var) {
        super(1, (f6c) xw1Var, (Context) zw1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = zw1Var;
        this.q1 = xw1Var;
        this.r1 = xw1Var.f;
        this.o1 = xw1Var.g;
        this.s1 = j6c.I.o();
        wh2 wh2Var = new wh2(this.a, zw1Var.a(), xw1Var, 0);
        this.p1 = wh2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = j6c.c5;
            this.I0 = j6c.u0(i, this.K0);
            cm.r3(this, j6c.u0(i, this.K0), false, null);
            cm.l3(this, ((double) cm.B(this.I0)) > 0.721d);
        } else {
            G(j6c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(on6.M0(2131745249, null));
        nk4.w(textView, j6c.d5, this.K0, 1, 20.0f);
        textView.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = cm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        af0 af0Var = new af0(false);
        this.l1 = af0Var;
        imageView.setImageDrawable(af0Var);
        imageView.setOnClickListener(new jh2(this, b));
        frameLayout.addView(imageView, zdf.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = j6c.xi;
        int u0 = j6c.u0(i2, this.K0);
        int M2 = cm.M(28.0f);
        bi9 bi9Var = new bi9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = bi9Var;
        this.F1 = !j6c.I.o();
        J0(j6c.I.o(), false);
        bi9Var.F(true);
        bi9Var.h = true;
        this.c2 = u0;
        bi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        ik1 ik1Var = new ik1((byte) 1, getContext(), this);
        this.y1 = ik1Var;
        ik1Var.setAnimation(bi9Var);
        ik1Var.setScaleType(ImageView.ScaleType.CENTER);
        ik1Var.setOnClickListener(new jh2(this, (byte) 2));
        frameLayout.addView(ik1Var, zdf.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new th2(getContext());
        bn9 bn9Var = new bn9(getContext(), null);
        this.u1 = bn9Var;
        bn9Var.setAdapter(wh2Var);
        bn9Var.setDrawSelection(false);
        bn9Var.setClipChildren(false);
        bn9Var.setClipToPadding(false);
        bn9Var.setHasFixedSize(true);
        bn9Var.setItemAnimator(null);
        bn9Var.setNestedScrollingEnabled(false);
        getContext();
        ug6 ug6Var = new ug6(0, false);
        this.v1 = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        bn9Var.setOnItemClickListener(new t(this, (byte) 12));
        bn9Var.setOnScrollListener(new x(this, (byte) 27));
        js4 js4Var = new js4(getContext(), this.K0);
        this.w1 = js4Var;
        js4Var.setViewType(14);
        js4Var.setVisibility(0);
        frameLayout.addView(js4Var, zdf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(bn9Var, zdf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = cm.M(6.0f);
        int u02 = j6c.u0(i2, this.K0);
        int i3 = j6c.zi;
        int u03 = j6c.u0(i3, this.K0);
        Drawable g0 = j6c.g0(M3, M3, M3, M3, u02, u03, u03);
        i7c M4 = m7c.M(i2);
        i7c M5 = m7c.M(i3);
        f6c f6cVar = this.K0;
        view.setBackground(g0);
        m7c.j(view, g0, M4, M5, f6cVar);
        view.setOnClickListener(new jh2(this, (byte) 3));
        frameLayout.addView(view, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(on6.M0(2131752097, null));
        } else {
            textView2.setText(on6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ko koVar = new ko(getContext(), true, true, true);
        this.B1 = koVar;
        koVar.getDrawable().q(true);
        koVar.n = false;
        koVar.setGravity(17);
        int i4 = j6c.Bi;
        m7c.U(koVar, i4, this.K0);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTypeface(cm.o());
        frameLayout.addView(koVar, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ko koVar2 = new ko(getContext(), true, true, true);
        this.C1 = koVar2;
        koVar2.getDrawable().q(true);
        koVar2.n = false;
        koVar2.setGravity(17);
        m7c.U(koVar2, i4, this.K0);
        koVar2.setTextSize(cm.M(12.0f));
        koVar2.setAlpha(0.0f);
        koVar2.setTranslationY(cm.M(11.0f));
        frameLayout.addView(koVar2, zdf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(on6.M0(2131745688, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new wd1((Object) this, (Object) zw1Var, (byte) 20));
            frameLayout.addView(textView3, zdf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (zw1Var.j() != null) {
                str = muc.k(zw1Var.j(), true);
            } else {
                TLRPC.Chat chat = zw1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(on6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, zdf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(l9c l9cVar) {
        if (l9cVar == null) {
            return;
        }
        float width = l9cVar.getWidth() / 2.0f;
        float width2 = l9cVar.getWidth();
        float height = l9cVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l9cVar, l9c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(ry3.e);
        ofFloat.addListener(new fa1((Object) l9cVar, (byte) 28));
        ofFloat.start();
    }

    public static i6c x0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (j6c.O0(string) != null && !j6c.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (j6c.O0(string2) != null && j6c.O0(string2).o()) {
            str2 = string2;
        }
        return z ? j6c.O0(str2) : j6c.O0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l9c A0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        zw1 zw1Var = this.t1;
        Activity parentActivity = zw1Var != null ? zw1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? cm.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = cm.K3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    pj4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
        if (bitmap2 != null) {
            return null;
        }
        l9c l9cVar = new l9c(parentActivity);
        l9cVar.setScaleType(ImageView.ScaleType.MATRIX);
        l9cVar.setImageBitmap(bitmap2);
        l9cVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        l9cVar.setRadius(0.0f);
        frameLayout.addView(l9cVar, new FrameLayout.LayoutParams(-1, -1));
        return l9cVar;
    }

    public final void B0() {
        if (!E0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = on6.M0(2131752155, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752156, null);
        alertDialog$Builder.j(on6.M0(2131752158, null), new wd(this) { // from class: kh2
            public final /* synthetic */ yh2 b;

            {
                this.b = this;
            }

            @Override // wd
            public final void p(ee eeVar2, int i) {
                byte b2 = b;
                yh2 yh2Var = this.b;
                switch (b2) {
                    case 0:
                        yh2Var.y0(false);
                        break;
                    default:
                        yh2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(on6.M0(2131752157, null), new wd(this) { // from class: kh2
            public final /* synthetic */ yh2 b;

            {
                this.b = this;
            }

            @Override // wd
            public final void p(ee eeVar2, int i) {
                byte b22 = b2;
                yh2 yh2Var = this.b;
                switch (b22) {
                    case 0:
                        yh2Var.y0(false);
                        break;
                    default:
                        yh2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void C0() {
        try {
            int u0 = j6c.u0(j6c.xi, this.K0);
            bi9 bi9Var = this.x1;
            if (bi9Var != null && u0 != this.c2) {
                this.c2 = u0;
                bi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            af0 af0Var = this.l1;
            if (af0Var != null) {
                int i = j6c.d5;
                af0Var.a(j6c.u0(i, this.K0));
                af0Var.b(j6c.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = j6c.u0(j6c.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                n0(u02);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void D0() {
        if (this.L || this.G1) {
            return;
        }
        j6c.b = false;
        TLRPC.WallPaper wallPaper = E0() ? null : this.q1.g;
        a54 a54Var = this.E1.a;
        boolean z = a54Var.a;
        boolean z2 = this.F1;
        xw1 xw1Var = this.q1;
        if (z) {
            xw1Var.r(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            xw1Var.r(a54Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        d42 d42Var = this.Q1;
        if (d42Var != null) {
            b52 b52Var = d42Var.A1;
            if (b52Var != null) {
                boolean z3 = this.F1;
                i01 i01Var = b52Var.P;
                ((ArrayList) i01Var.e).clear();
                WallpapersListActivity.I0((ArrayList) i01Var.e, z3);
                i01Var.f();
            }
            this.Q1.N();
        }
        wh2 wh2Var = this.p1;
        if (wh2Var == null || wh2Var.d == null) {
            return;
        }
        for (int i = 0; i < wh2Var.d.size(); i++) {
            ((xh2) wh2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        wh2Var.f();
    }

    public final boolean E0() {
        if (this.E1 == null) {
            return false;
        }
        a54 a54Var = this.O1;
        r7c r7cVar = a54Var != null ? a54Var.c : null;
        if (r7cVar == null) {
            r7cVar = r7c.d("❌");
        }
        a54 a54Var2 = this.E1.a;
        r7c r7cVar2 = a54Var2 != null ? a54Var2.c : null;
        if (r7cVar2 == null) {
            r7cVar2 = r7c.d("❌");
        }
        return !r7c.a(r7cVar, r7cVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        ki2 e = ki2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new uh2(this, e), false);
                return;
            }
            vh2 vh2Var = new vh2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            ji2 ji2Var = e.f;
            boolean z = currentTimeMillis - ji2Var.b > 7200000;
            if (((ArrayList) ji2Var.d) == null || !ji2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                ji2 ji2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) ji2Var2.e;
                tl_getUniqueGiftChatThemes.hash = ji2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                iu3 iu3Var = ki2.s;
                Objects.requireNonNull(iu3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new zh2(iu3Var, b), new ai2(e, vh2Var, b));
            }
        }
    }

    public final void G0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        xh2 xh2Var = new xh2((a54) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            a54 a54Var = this.q1.f;
            this.O1 = a54Var;
            if (a54Var != null) {
                a54Var.k();
            }
        }
        arrayList2.add(0, xh2Var);
        if (!this.N1) {
            this.E1 = xh2Var;
        }
        a54 a54Var2 = this.O1;
        r7c r7cVar = a54Var2 != null ? a54Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            a54 a54Var3 = (a54) arrayList.get(i);
            xh2 xh2Var2 = new xh2(a54Var3);
            a54Var3.m(this.a);
            xh2Var2.c = this.F1 ? 1 : 0;
            if (r7c.a(a54Var3.c, r7cVar)) {
                arrayList2.add(1, xh2Var2);
                z = true;
            } else {
                arrayList2.add(xh2Var2);
            }
            i++;
            z = z;
        }
        a54 a54Var4 = this.O1;
        if (a54Var4 != null && !z) {
            xh2 xh2Var3 = new xh2(a54Var4);
            a54Var4.m(this.a);
            xh2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, xh2Var3);
        }
        wh2 wh2Var = this.p1;
        wh2Var.d = arrayList2;
        wh2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            I0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        P0(true);
    }

    public final void H0() {
        if (this.L || this.G1) {
            return;
        }
        this.H1 = false;
        this.t1.getClass();
        TLRPC.WallPaper wallPaper = E0() ? null : this.o1;
        a54 a54Var = this.E1.a;
        boolean z = a54Var.a;
        boolean z2 = this.F1;
        xw1 xw1Var = this.q1;
        if (z) {
            xw1Var.r(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            xw1Var.r(a54Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void I0(boolean z) {
        wh2 wh2Var = this.p1;
        ArrayList arrayList = wh2Var.d;
        a54 a54Var = this.O1;
        ug6 ug6Var = this.v1;
        bn9 bn9Var = this.u1;
        if (a54Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (r7c.a(((xh2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (xh2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                wh2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, wh2Var.d.size() - 1);
                if (z) {
                    bn9Var.E0(min);
                } else {
                    ug6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (xh2) arrayList.get(0);
            wh2Var.E(0);
            if (z) {
                bn9Var.E0(0);
            } else {
                ug6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            ik1 ik1Var = this.y1;
            bi9 bi9Var = this.x1;
            if (z2) {
                bi9Var.L(z ? bi9Var.e[0] : 0);
                if (ik1Var != null) {
                    ik1Var.d();
                    return;
                }
                return;
            }
            int i = z ? bi9Var.e[0] - 1 : 0;
            bi9Var.J(i, false, true);
            bi9Var.L(i);
            if (ik1Var != null) {
                ik1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(boolean z) {
        Bitmap bitmap;
        if (this.L || this.a2) {
            return;
        }
        ValueAnimator valueAnimator = this.L1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zw1 zw1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) zw1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = zw1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = cm.B0(window);
            Bitmap B02 = B0 != null ? cm.B0(window2) : null;
            if (B0 != null) {
                if (B02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(B0, r6[0] - r7[0], r6[1] - r7[1], (Paint) null);
                    canvas.drawBitmap(B02, 0.0f, 0.0f, (Paint) null);
                    B0.recycle();
                    B02.recycle();
                    ik1 ik1Var = this.y1;
                    if (bitmap == null) {
                        l9c.a(bitmap, null, ik1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        ik1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        ik1Var.setAlpha(1.0f);
                    }
                    ik1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (ik1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (ik1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    uz1 uz1Var = l9c.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    l9c l9cVar = new l9c(getContext());
                    l9cVar.setScaleType(ImageView.ScaleType.MATRIX);
                    l9cVar.setImageBitmap(bitmap);
                    l9cVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    l9cVar.n = ik1Var;
                    l9cVar.r = colorFilter;
                    l9cVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = l9cVar;
                    l9cVar.setOnTouchListener(new a72((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new mh2(this, l9cVar, sqrt, z));
                    this.L1.addListener(new fa1((Object) this, (byte) 27));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(ry3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    cm.f3(new ytc((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        bitmap = null;
        ik1 ik1Var2 = this.y1;
        if (bitmap == null) {
        }
        ik1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (ik1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (ik1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        uz1 uz1Var2 = l9c.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        l9c l9cVar2 = new l9c(getContext());
        l9cVar2.setScaleType(ImageView.ScaleType.MATRIX);
        l9cVar2.setImageBitmap(bitmap);
        l9cVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        l9cVar2.n = ik1Var2;
        l9cVar2.r = colorFilter2;
        l9cVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = l9cVar2;
        l9cVar2.setOnTouchListener(new a72((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new mh2(this, l9cVar2, sqrt2, z));
        this.L1.addListener(new fa1((Object) this, (byte) 27));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(ry3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        cm.f3(new ytc((byte) 12, this, z));
    }

    public final void L0(f9c f9cVar) {
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        zw1 zw1Var = this.t1;
        f9cVar.a.a = zw1Var.getResourceProvider();
        f9cVar.u1 = new sh2(this);
        vh0Var.c = new vc((byte) 24);
        vh0Var.d = new hh2(this, (byte) 5);
        vh0Var.b = new hh2(this, (byte) 6);
        vh0Var.e = true;
        this.P1 = f9cVar;
        zw1Var.showAsSheet(f9cVar, vh0Var);
    }

    @Override // jz0
    public final ArrayList N() {
        lh2 lh2Var = new lh2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.z7) {
            e eVar = this.P1;
            if (eVar instanceof f9c) {
                arrayList.addAll(((f9c) eVar).c1());
                return arrayList;
            }
        }
        d42 d42Var = this.Q1;
        if (d42Var != null) {
            arrayList.addAll(d42Var.h());
        }
        int i = 0;
        arrayList.add(new o7c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, lh2Var, j6c.b5));
        int i2 = j6c.xi;
        View view = this.A1;
        arrayList.add(new o7c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o7c) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void N0(i6c i6cVar) {
        if (i6cVar == null || i6cVar == j6c.I) {
            return;
        }
        this.a2 = true;
        try {
            v18.e().k(v18.y4, i6cVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void O0() {
        TextView textView = this.n1;
        if (textView != null) {
            m7c.X(textView, j6c.j5, this.K0);
            int M = cm.M(6.0f);
            int i = j6c.xi;
            int o = lq2.o(j6c.u0(i, this.K0), 76);
            w2a g0 = j6c.g0(M, M, M, M, 0, o, o);
            i7c g = m7c.g(i, 76);
            f6c f6cVar = this.K0;
            textView.setBackground(g0);
            m7c.j(textView, g0, null, g, f6cVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = j6c.j7;
            m7c.X(textView2, i2, this.K0);
            int M2 = cm.M(6.0f);
            int o2 = lq2.o(j6c.u0(i2, this.K0), 76);
            w2a g02 = j6c.g0(M2, M2, M2, M2, 0, o2, o2);
            i7c g2 = m7c.g(i2, 76);
            f6c f6cVar2 = this.K0;
            textView2.setBackground(g02);
            m7c.j(textView2, g02, null, g2, f6cVar2);
        }
        int i3 = j6c.d5;
        w2a c0 = j6c.c0(lq2.o(j6c.u0(i3, this.K0), 30), 1, -1);
        i7c g3 = m7c.g(i3, 30);
        f6c f6cVar3 = this.K0;
        ImageView imageView = this.k1;
        m7c.R(imageView, c0, null, g3, f6cVar3);
        int u0 = j6c.u0(i3, this.K0);
        af0 af0Var = this.l1;
        af0Var.a(u0);
        af0Var.b(j6c.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = j6c.xi;
        m7c.R(this.y1, j6c.c0(lq2.o(j6c.u0(i4, this.K0), 30), 1, -1), null, m7c.g(i4, 30), this.K0);
        int i5 = j6c.g5;
        f6c f6cVar4 = this.K0;
        TextView textView3 = this.D1;
        m7c.X(textView3, i5, f6cVar4);
        int M3 = cm.M(6.0f);
        int o3 = lq2.o(j6c.u0(i4, this.K0), 76);
        m7c.R(textView3, j6c.g0(M3, M3, M3, M3, 0, o3, o3), null, m7c.g(i4, 76), this.K0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, ko] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(boolean z) {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        a54 a54Var;
        zw1 zw1Var = this.t1;
        TLRPC.Chat chat = zw1Var.e;
        byte b = 0;
        if (chat != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            zw1Var.getMessagesController().G0().a(zw1Var.a(), new ih2(this, b));
        }
        boolean z4 = this.N1;
        js4 js4Var = this.w1;
        af0 af0Var = this.l1;
        TextView textView = this.n1;
        ?? r10 = this.C1;
        TextView textView2 = this.m1;
        TextView textView3 = this.D1;
        View view = this.A1;
        ko koVar = this.B1;
        if (!z4) {
            af0Var.c(z, 1.0f);
            view.setEnabled(false);
            cm.W3(textView3, false, 0.9f, false, z);
            cm.W3(textView2, false, 0.9f, false, z);
            cm.W3(view, false, 1.0f, false, z);
            cm.W3(koVar, false, 0.9f, false, z);
            cm.W3(r10, false, 0.9f, false, z);
            cm.W3(textView, false, 0.9f, false, z);
            cm.W3(js4Var, true, 1.0f, true, z);
            return;
        }
        cm.W3(js4Var, false, 1.0f, true, z);
        if (!E0()) {
            af0Var.c(z, 1.0f);
            view.setEnabled(false);
            cm.W3(textView3, true, 0.9f, false, z);
            cm.W3(textView2, true, 0.9f, false, z);
            cm.W3(view, false, 1.0f, false, z);
            cm.W3(koVar, false, 0.9f, false, z);
            cm.W3(r10, false, 0.9f, false, z);
            cm.W3(textView, false, 0.9f, false, z);
            return;
        }
        af0Var.c(z, 0.0f);
        view.setEnabled(true);
        xh2 xh2Var = this.E1;
        if (xh2Var == null || (a54Var = xh2Var.a) == null || !a54Var.a) {
            koVar.setText(on6.M0(2131752206, null));
            if (chat != null && (tL_premium_boostsStatus = this.X1) != null && tL_premium_boostsStatus.level < zw1Var.getMessagesController().q4.p2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                mq2 mq2Var = this.U1;
                if (mq2Var == null) {
                    mq2Var = new mq2(R.drawable.mini_switch_lock, 0);
                    this.U1 = mq2Var;
                    mq2Var.n = 1;
                }
                spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.G(zw1Var.getMessagesController().q4.p2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || koVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.Z1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Z1 = null;
                }
                if (z3) {
                    this.Y1 = z2 ? 1.0f : 0.0f;
                    koVar.setTranslationY((-cm.M(7.0f)) * this.Y1);
                } else {
                    float f = this.Y1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.Z1 = ofFloat;
                    ofFloat.addUpdateListener(new h12(this, (byte) 13));
                    this.Z1.addListener(new a8((byte) 19, (Object) this, z2));
                    this.Z1.start();
                }
                cm.W3(textView3, false, 0.9f, false, z);
                cm.W3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                cm.W3(view, z5, 1.0f, false, z);
                cm.W3(koVar, z5, 0.9f, false, z);
                cm.V3(r10, z2, 0.9f, false, 0.7f, z, null);
                cm.W3(textView, z5, 0.9f, false, z);
            }
        } else {
            koVar.setText(on6.M0(2131752173, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.Z1;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        cm.W3(textView3, false, 0.9f, false, z);
        cm.W3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        cm.W3(view, z52, 1.0f, false, z);
        cm.W3(koVar, z52, 0.9f, false, z);
        cm.V3(r10, z2, 0.9f, false, 0.7f, z, null);
        cm.W3(textView, z52, 0.9f, false, z);
    }

    @Override // jz0
    public final boolean Y(MotionEvent motionEvent) {
        if (motionEvent == null || !E0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.t1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // jz0
    public final void Z(float f) {
        qr5 qr5Var = this.M1;
        if (qr5Var != null) {
            qr5Var.a();
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            v18.f(this.a).d(new hh2(this, (byte) 0));
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        v18.e().n(this, v18.n4);
        super.dismiss();
        this.t1.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        l9c A0 = (z || this.F1 == z2) ? null : A0();
        if (!this.G1) {
            xw1 xw1Var = this.q1;
            TLRPC.WallPaper wallPaper = xw1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            xw1Var.r(this.r1, wallPaper, A0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            i6c x0 = j6c.I.o() == z2 ? j6c.I : x0(z2);
            if (this.b2) {
                N0(x0);
            } else {
                j6c.q(x0, false, z2);
            }
        }
        this.b2 = false;
        M0(A0);
    }

    @Override // jz0
    public final void k0() {
        int u0;
        super.k0();
        C0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = j6c.u0(j6c.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            cm.r3(this, u0, false, null);
            cm.l3(this, ((double) cm.B(u0)) > 0.721d);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        B0();
    }

    @Override // jz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        ki2 e = ki2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        v18.e().b(this, v18.n4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            F0();
        } else {
            G0(e.d(7));
        }
        if (this.t1.j() == null || hwa.a1 <= 0 || this.t1.j().self) {
            return;
        }
        hwa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", hwa.a1).apply();
        qr5 qr5Var = new qr5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = qr5Var;
        qr5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-cm.M(8.0f));
        boolean z = this.F1;
        qr5 qr5Var2 = this.M1;
        if (z) {
            qr5Var2.setText(cm.V2(on6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
        } else {
            qr5Var2.setText(cm.V2(on6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
        }
        cm.g3(new hh2(this, b), 1500L);
        this.c.addView(this.M1, zdf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // jz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.c5));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(boolean z) {
        long j;
        TLRPC.ChatTheme chatTheme;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z2;
        char c;
        TLRPC.User j2;
        boolean z3;
        if (this.V1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        byte b = 1;
        zw1 zw1Var = this.t1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < zw1Var.getMessagesController().q4.p2.f()) {
            zw1Var.getMessagesController().G0().b(zw1Var.a(), this.X1, new ih2(this, b));
            return;
        }
        a54 a54Var = this.E1.a;
        w41 w41Var = null;
        if (a54Var != this.O1) {
            TLRPC.ChatTheme chatTheme2 = !a54Var.a ? a54Var.d : null;
            if (a54Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) ki2.e(a54Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) a54Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = a54Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                ek.k0(getContext(), this.K0, this.a, tL_starGiftUnique, j, new hh2(this, b));
                                return;
                            }
                            ki2.e(this.a).a(zw1Var.a(), false, false);
                            ki2.e(this.a).q(zw1Var.a(), r7c.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = E0() ? null : this.q1.g;
                            boolean z4 = this.F1;
                            boolean z5 = this.s1;
                            l9c A0 = z4 != z5 ? A0() : null;
                            z2 = a54Var.a;
                            xw1 xw1Var = this.q1;
                            if (z2) {
                                c = 0;
                                xw1Var.r(null, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                xw1Var.r(a54Var, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            }
                            M0(A0);
                            this.G1 = true;
                            j2 = zw1Var.j();
                            if (j2 != null && !j2.self) {
                                z3 = a54Var.a;
                                elb elbVar = new elb(getContext(), null, 1, -1, a54Var.e(), zw1Var.getResourceProvider());
                                elbVar.c.setVisibility(8);
                                String str = j2.first_name;
                                TextView textView = elbVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    le9.r("ThemeAlsoAppliedForHint", null, 2131743709, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    le9.r("ThemeAlsoDisabledForHint", null, 2131743708, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                w41Var = w41.g(zw1Var, elbVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    ki2.e(this.a).a(zw1Var.a(), false, false);
                    ki2.e(this.a).q(zw1Var.a(), r7c.c(chatTheme2), chatTheme2, true);
                    if (E0()) {
                    }
                    boolean z42 = this.F1;
                    boolean z52 = this.s1;
                    if (z42 != z52) {
                    }
                    z2 = a54Var.a;
                    xw1 xw1Var2 = this.q1;
                    if (z2) {
                    }
                    M0(A0);
                    this.G1 = true;
                    j2 = zw1Var.j();
                    if (j2 != null) {
                        z3 = a54Var.a;
                        elb elbVar2 = new elb(getContext(), null, 1, -1, a54Var.e(), zw1Var.getResourceProvider());
                        elbVar2.c.setVisibility(8);
                        String str2 = j2.first_name;
                        TextView textView2 = elbVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        w41Var = w41.g(zw1Var, elbVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = a54Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            ki2.e(this.a).a(zw1Var.a(), false, false);
            ki2.e(this.a).q(zw1Var.a(), r7c.c(chatTheme2), chatTheme2, true);
            if (E0()) {
            }
            boolean z422 = this.F1;
            boolean z522 = this.s1;
            if (z422 != z522) {
            }
            z2 = a54Var.a;
            xw1 xw1Var22 = this.q1;
            if (z2) {
            }
            M0(A0);
            this.G1 = true;
            j2 = zw1Var.j();
            if (j2 != null) {
            }
        }
        dismiss();
        if (w41Var != null) {
            w41Var.j();
        }
    }
}
