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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vg2 extends vy0 implements kv7 {
    public static final /* synthetic */ int b2 = 0;
    public final TextView A1;
    public ug2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public v0c G1;
    public float H1;
    public ValueAnimator I1;
    public tm5 J1;
    public boolean K1;
    public c24 L1;
    public e M1;
    public b32 N1;
    public j7a O1;
    public jo P1;
    public boolean Q1;
    public ip2 R1;
    public boolean S1;
    public boolean T1;
    public TL_stories.TL_premium_boostsStatus U1;
    public float V1;
    public ValueAnimator W1;
    public boolean X1;
    public boolean Y1;
    public int Z1;
    public int a2;
    public final ImageView h1;
    public final pe0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final tg2 m1;
    public final ew1 n1;
    public final c24 o1;
    public final boolean p1;
    public final gw1 q1;
    public final ag9 r1;
    public final lb6 s1;
    public final oo4 t1;
    public final ab9 u1;
    public final oj1 v1;
    public final qg2 w1;
    public final View x1;
    public final jo y1;
    public final jo z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg2(gw1 gw1Var, ew1 ew1Var) {
        super(1, (rxb) ew1Var, (Context) gw1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = gw1Var;
        this.n1 = ew1Var;
        this.o1 = ew1Var.f;
        this.l1 = ew1Var.g;
        this.p1 = vxb.I.o();
        tg2 tg2Var = new tg2(this.a, gw1Var.a(), ew1Var, 0);
        this.m1 = tg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = vxb.c5;
            this.F0 = vxb.u0(i, this.H0);
            bm.r3(this, vxb.u0(i, this.H0), false, null);
            bm.l3(this, ((double) bm.B(this.F0)) > 0.721d);
        } else {
            I(vxb.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(fi6.M0(2131745285, null));
        zu2.s(textView, vxb.d5, this.H0, 1, 20.0f);
        textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = bm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        pe0 pe0Var = new pe0(false);
        this.i1 = pe0Var;
        imageView.setImageDrawable(pe0Var);
        imageView.setOnClickListener(new gg2(this, b));
        frameLayout.addView(imageView, x2f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, x2f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = vxb.xi;
        int u0 = vxb.u0(i2, this.H0);
        int M2 = bm.M(28.0f);
        ab9 ab9Var = new ab9(R.raw.sun_outline, M2, M2, false, null);
        this.u1 = ab9Var;
        this.C1 = !vxb.I.o();
        J0(vxb.I.o(), false);
        ab9Var.F(true);
        ab9Var.h = true;
        this.Z1 = u0;
        ab9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        oj1 oj1Var = new oj1((byte) 1, getContext(), this);
        this.v1 = oj1Var;
        oj1Var.setAnimation(ab9Var);
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        oj1Var.setOnClickListener(new gg2(this, (byte) 2));
        frameLayout.addView(oj1Var, x2f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new qg2(getContext());
        ag9 ag9Var = new ag9(getContext(), null);
        this.r1 = ag9Var;
        ag9Var.setAdapter(tg2Var);
        ag9Var.setDrawSelection(false);
        ag9Var.setClipChildren(false);
        ag9Var.setClipToPadding(false);
        ag9Var.setHasFixedSize(true);
        ag9Var.setItemAnimator(null);
        ag9Var.setNestedScrollingEnabled(false);
        getContext();
        lb6 lb6Var = new lb6(0, false);
        this.s1 = lb6Var;
        ag9Var.setLayoutManager(lb6Var);
        ag9Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        ag9Var.setOnItemClickListener(new u(this, (byte) 12));
        ag9Var.setOnScrollListener(new y(this, (byte) 27));
        oo4 oo4Var = new oo4(getContext(), this.H0);
        this.t1 = oo4Var;
        oo4Var.setViewType(14);
        oo4Var.setVisibility(0);
        frameLayout.addView(oo4Var, x2f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ag9Var, x2f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = bm.M(6.0f);
        int u02 = vxb.u0(i2, this.H0);
        int i3 = vxb.zi;
        int u03 = vxb.u0(i3, this.H0);
        Drawable g0 = vxb.g0(M3, M3, M3, M3, u02, u03, u03);
        tyb M4 = xyb.M(i2);
        tyb M5 = xyb.M(i3);
        rxb rxbVar = this.H0;
        view.setBackground(g0);
        xyb.j(view, g0, M4, M5, rxbVar);
        view.setOnClickListener(new gg2(this, (byte) 3));
        frameLayout.addView(view, x2f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(fi6.M0(2131752097, null));
        } else {
            textView2.setText(fi6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, x2f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.y1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = vxb.Bi;
        xyb.U(joVar, i4, this.H0);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        frameLayout.addView(joVar, x2f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.z1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        xyb.U(joVar2, i4, this.H0);
        joVar2.setTextSize(bm.M(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(bm.M(11.0f));
        frameLayout.addView(joVar2, x2f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(fi6.M0(2131745724, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new fd1((Object) this, (Object) gw1Var, (byte) 20));
            frameLayout.addView(textView3, x2f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (gw1Var.h() != null) {
                str = klc.k(gw1Var.h(), true);
            } else {
                TLRPC.Chat chat = gw1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(fi6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, x2f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(v0c v0cVar) {
        if (v0cVar == null) {
            return;
        }
        float width = v0cVar.getWidth() / 2.0f;
        float width2 = v0cVar.getWidth();
        float height = v0cVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v0cVar, v0c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(bw3.e);
        ofFloat.addListener(new o91((Object) v0cVar, (byte) 27));
        ofFloat.start();
    }

    public static uxb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (vxb.O0(string) != null && !vxb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (vxb.O0(string2) != null && vxb.O0(string2).o()) {
            str2 = string2;
        }
        return z ? vxb.O0(str2) : vxb.O0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v0c A0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        gw1 gw1Var = this.q1;
        Activity parentActivity = gw1Var != null ? gw1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? bm.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = bm.K3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    zf4.g(th, true);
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
        v0c v0cVar = new v0c(parentActivity);
        v0cVar.setScaleType(ImageView.ScaleType.MATRIX);
        v0cVar.setImageBitmap(bitmap2);
        v0cVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        v0cVar.setRadius(0.0f);
        frameLayout.addView(v0cVar, new FrameLayout.LayoutParams(-1, -1));
        return v0cVar;
    }

    public final void B0() {
        if (!E0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fi6.M0(2131752155, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752156, null);
        alertDialog$Builder.j(fi6.M0(2131752158, null), new vd(this) { // from class: hg2
            public final /* synthetic */ vg2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i) {
                byte b3 = b;
                vg2 vg2Var = this.b;
                switch (b3) {
                    case 0:
                        vg2Var.z0(false);
                        break;
                    default:
                        vg2Var.dismiss();
                        break;
                }
            }
        });
        final byte b3 = 1;
        alertDialog$Builder.g(fi6.M0(2131752157, null), new vd(this) { // from class: hg2
            public final /* synthetic */ vg2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i) {
                byte b32 = b3;
                vg2 vg2Var = this.b;
                switch (b32) {
                    case 0:
                        vg2Var.z0(false);
                        break;
                    default:
                        vg2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void C0() {
        try {
            int u0 = vxb.u0(vxb.xi, this.H0);
            ab9 ab9Var = this.u1;
            if (ab9Var != null && u0 != this.Z1) {
                this.Z1 = u0;
                ab9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            pe0 pe0Var = this.i1;
            if (pe0Var != null) {
                int i = vxb.d5;
                pe0Var.a(vxb.u0(i, this.H0));
                pe0Var.b(vxb.u0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = vxb.u0(vxb.b5, this.H0);
            if (u02 != this.a2) {
                this.a2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void D0() {
        if (this.I || this.D1) {
            return;
        }
        vxb.b = false;
        TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
        c24 c24Var = this.B1.a;
        boolean z = c24Var.a;
        boolean z2 = this.C1;
        ew1 ew1Var = this.n1;
        if (z) {
            ew1Var.r(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            ew1Var.r(c24Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            z32 z32Var = b32Var.x1;
            if (z32Var != null) {
                boolean z3 = this.C1;
                uz0 uz0Var = z32Var.M;
                ((ArrayList) uz0Var.e).clear();
                WallpapersListActivity.B0((ArrayList) uz0Var.e, z3);
                uz0Var.f();
            }
            this.N1.O();
        }
        tg2 tg2Var = this.m1;
        if (tg2Var == null || tg2Var.d == null) {
            return;
        }
        for (int i = 0; i < tg2Var.d.size(); i++) {
            ((ug2) tg2Var.d.get(i)).c = this.C1 ? 1 : 0;
        }
        tg2Var.f();
    }

    public final boolean E0() {
        if (this.B1 == null) {
            return false;
        }
        c24 c24Var = this.L1;
        czb czbVar = c24Var != null ? c24Var.c : null;
        if (czbVar == null) {
            czbVar = czb.d("❌");
        }
        c24 c24Var2 = this.B1.a;
        czb czbVar2 = c24Var2 != null ? c24Var2.c : null;
        if (czbVar2 == null) {
            czbVar2 = czb.d("❌");
        }
        return !czb.a(czbVar, czbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (this.Q1) {
            return;
        }
        hh2 e = hh2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.Q1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new rg2(this, e), false);
                return;
            }
            sg2 sg2Var = new sg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            gh2 gh2Var = e.f;
            boolean z = currentTimeMillis - gh2Var.b > 7200000;
            if (((ArrayList) gh2Var.d) == null || !gh2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                gh2 gh2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) gh2Var2.e;
                tl_getUniqueGiftChatThemes.hash = gh2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                qr3 qr3Var = hh2.s;
                Objects.requireNonNull(qr3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new wg2(qr3Var, b), new xg2(e, sg2Var, b));
            }
        }
    }

    public final void G0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ug2 ug2Var = new ug2((c24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            c24 c24Var = this.n1.f;
            this.L1 = c24Var;
            if (c24Var != null) {
                c24Var.k();
            }
        }
        arrayList2.add(0, ug2Var);
        if (!this.K1) {
            this.B1 = ug2Var;
        }
        c24 c24Var2 = this.L1;
        czb czbVar = c24Var2 != null ? c24Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            c24 c24Var3 = (c24) arrayList.get(i);
            ug2 ug2Var2 = new ug2(c24Var3);
            c24Var3.m(this.a);
            ug2Var2.c = this.C1 ? 1 : 0;
            if (czb.a(c24Var3.c, czbVar)) {
                arrayList2.add(1, ug2Var2);
                z = true;
            } else {
                arrayList2.add(ug2Var2);
            }
            i++;
            z = z;
        }
        c24 c24Var4 = this.L1;
        if (c24Var4 != null && !z) {
            ug2 ug2Var3 = new ug2(c24Var4);
            c24Var4.m(this.a);
            ug2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, ug2Var3);
        }
        tg2 tg2Var = this.m1;
        tg2Var.d = arrayList2;
        tg2Var.f();
        this.v1.setVisibility(0);
        if (!this.K1) {
            I0(false);
            this.r1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.K1 = true;
        P0(true);
    }

    public final void H0() {
        if (this.I || this.D1) {
            return;
        }
        this.E1 = false;
        this.q1.getClass();
        TLRPC.WallPaper wallPaper = E0() ? null : this.l1;
        c24 c24Var = this.B1.a;
        boolean z = c24Var.a;
        boolean z2 = this.C1;
        ew1 ew1Var = this.n1;
        if (z) {
            ew1Var.r(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            ew1Var.r(c24Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void I0(boolean z) {
        tg2 tg2Var = this.m1;
        ArrayList arrayList = tg2Var.d;
        c24 c24Var = this.L1;
        lb6 lb6Var = this.s1;
        ag9 ag9Var = this.r1;
        if (c24Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (czb.a(((ug2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (ug2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.F1 = i;
                tg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, tg2Var.d.size() - 1);
                if (z) {
                    ag9Var.D0(min);
                } else {
                    lb6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ug2) arrayList.get(0);
            tg2Var.E(0);
            if (z) {
                ag9Var.D0(0);
            } else {
                lb6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        if (this.C1 != z) {
            this.C1 = z;
            oj1 oj1Var = this.v1;
            ab9 ab9Var = this.u1;
            if (z2) {
                ab9Var.L(z ? ab9Var.e[0] : 0);
                if (oj1Var != null) {
                    oj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? ab9Var.e[0] - 1 : 0;
            ab9Var.J(i, false, true);
            ab9Var.L(i);
            if (oj1Var != null) {
                oj1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(boolean z) {
        char c;
        Bitmap bitmap;
        if (this.I || this.X1) {
            return;
        }
        ValueAnimator valueAnimator = this.I1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gw1 gw1Var = this.q1;
        FrameLayout frameLayout = (FrameLayout) gw1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = gw1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = bm.B0(window);
            Bitmap B02 = B0 != null ? bm.B0(window2) : null;
            if (B0 != null) {
                if (B02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    c = 0;
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(B0, r6[0] - r13[0], r6[1] - r13[1], (Paint) null);
                    canvas.drawBitmap(B02, 0.0f, 0.0f, (Paint) null);
                    B0.recycle();
                    B02.recycle();
                    oj1 oj1Var = this.v1;
                    if (bitmap == null) {
                        v0c.a(bitmap, null, oj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        oj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        oj1Var.setAlpha(1.0f);
                    }
                    oj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (oj1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (oj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    xy1 xy1Var = v0c.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    v0c v0cVar = new v0c(getContext());
                    v0cVar.setScaleType(ImageView.ScaleType.MATRIX);
                    v0cVar.setImageBitmap(bitmap);
                    v0cVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.u1.getColorFilter();
                    v0cVar.n = oj1Var;
                    v0cVar.r = colorFilter;
                    v0cVar.setRadius(!z ? 0.0f : sqrt);
                    this.G1 = v0cVar;
                    v0cVar.setOnTouchListener(new y52((byte) 2));
                    this.H1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I1 = ofFloat;
                    ofFloat.addUpdateListener(new jg2(this, v0cVar, sqrt, z));
                    this.I1.addListener(new o91(this, b));
                    this.I1.setDuration(400L);
                    this.I1.setInterpolator(bw3.e);
                    this.I1.start();
                    frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
                    bm.f3(new vkc((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        oj1 oj1Var2 = this.v1;
        if (bitmap == null) {
        }
        oj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (oj1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (oj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        xy1 xy1Var2 = v0c.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        v0c v0cVar2 = new v0c(getContext());
        v0cVar2.setScaleType(ImageView.ScaleType.MATRIX);
        v0cVar2.setImageBitmap(bitmap);
        v0cVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.u1.getColorFilter();
        v0cVar2.n = oj1Var2;
        v0cVar2.r = colorFilter2;
        v0cVar2.setRadius(!z ? 0.0f : sqrt2);
        this.G1 = v0cVar2;
        v0cVar2.setOnTouchListener(new y52((byte) 2));
        this.H1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I1 = ofFloat2;
        ofFloat2.addUpdateListener(new jg2(this, v0cVar2, sqrt2, z));
        this.I1.addListener(new o91(this, b));
        this.I1.setDuration(400L);
        this.I1.setInterpolator(bw3.e);
        this.I1.start();
        frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
        bm.f3(new vkc((byte) 12, this, z));
    }

    public final void L0(p0c p0cVar) {
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        gw1 gw1Var = this.q1;
        p0cVar.a.a = gw1Var.getResourceProvider();
        p0cVar.r1 = new pg2(this);
        kh0Var.c = new vc((byte) 24);
        kh0Var.d = new eg2(this, (byte) 5);
        kh0Var.b = new eg2(this, (byte) 6);
        kh0Var.e = true;
        this.M1 = p0cVar;
        gw1Var.showAsSheet(p0cVar, kh0Var);
    }

    public final void N0(uxb uxbVar) {
        if (uxbVar == null || uxbVar == vxb.I) {
            return;
        }
        this.X1 = true;
        try {
            ov7.e().k(ov7.y4, uxbVar, Boolean.FALSE, null, -1);
        } finally {
            this.X1 = false;
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            xyb.X(textView, vxb.j5, this.H0);
            int M = bm.M(6.0f);
            int i = vxb.xi;
            int o = hp2.o(vxb.u0(i, this.H0), 76);
            tv9 g0 = vxb.g0(M, M, M, M, 0, o, o);
            tyb g = xyb.g(i, 76);
            rxb rxbVar = this.H0;
            textView.setBackground(g0);
            xyb.j(textView, g0, null, g, rxbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = vxb.j7;
            xyb.X(textView2, i2, this.H0);
            int M2 = bm.M(6.0f);
            int o2 = hp2.o(vxb.u0(i2, this.H0), 76);
            tv9 g02 = vxb.g0(M2, M2, M2, M2, 0, o2, o2);
            tyb g2 = xyb.g(i2, 76);
            rxb rxbVar2 = this.H0;
            textView2.setBackground(g02);
            xyb.j(textView2, g02, null, g2, rxbVar2);
        }
        int i3 = vxb.d5;
        tv9 c0 = vxb.c0(hp2.o(vxb.u0(i3, this.H0), 30), 1, -1);
        tyb g3 = xyb.g(i3, 30);
        rxb rxbVar3 = this.H0;
        ImageView imageView = this.h1;
        xyb.R(imageView, c0, null, g3, rxbVar3);
        int u0 = vxb.u0(i3, this.H0);
        pe0 pe0Var = this.i1;
        pe0Var.a(u0);
        pe0Var.b(vxb.u0(i3, this.H0));
        imageView.invalidate();
        int i4 = vxb.xi;
        xyb.R(this.v1, vxb.c0(hp2.o(vxb.u0(i4, this.H0), 30), 1, -1), null, xyb.g(i4, 30), this.H0);
        int i5 = vxb.g5;
        rxb rxbVar4 = this.H0;
        TextView textView3 = this.A1;
        xyb.X(textView3, i5, rxbVar4);
        int M3 = bm.M(6.0f);
        int o3 = hp2.o(vxb.u0(i4, this.H0), 76);
        xyb.R(textView3, vxb.g0(M3, M3, M3, M3, 0, o3, o3), null, xyb.g(i4, 76), this.H0);
    }

    @Override // vy0
    public final ArrayList P() {
        ig2 ig2Var = new ig2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof p0c) {
                arrayList.addAll(((p0c) eVar).V0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new zyb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ig2Var, vxb.b5));
        int i2 = vxb.xi;
        View view = this.x1;
        arrayList.add(new zyb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zyb) obj).n = this.n1;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, jo] */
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
        c24 c24Var;
        gw1 gw1Var = this.q1;
        TLRPC.Chat chat = gw1Var.e;
        byte b = 0;
        if (chat != null && !this.S1 && !this.T1 && this.U1 == null) {
            this.S1 = true;
            gw1Var.getMessagesController().G0().a(gw1Var.a(), new fg2(this, b));
        }
        boolean z4 = this.K1;
        oo4 oo4Var = this.t1;
        pe0 pe0Var = this.i1;
        TextView textView = this.k1;
        ?? r10 = this.z1;
        TextView textView2 = this.j1;
        TextView textView3 = this.A1;
        View view = this.x1;
        jo joVar = this.y1;
        if (!z4) {
            pe0Var.c(z, 1.0f);
            view.setEnabled(false);
            bm.W3(textView3, false, 0.9f, false, z);
            bm.W3(textView2, false, 0.9f, false, z);
            bm.W3(view, false, 1.0f, false, z);
            bm.W3(joVar, false, 0.9f, false, z);
            bm.W3(r10, false, 0.9f, false, z);
            bm.W3(textView, false, 0.9f, false, z);
            bm.W3(oo4Var, true, 1.0f, true, z);
            return;
        }
        bm.W3(oo4Var, false, 1.0f, true, z);
        if (!E0()) {
            pe0Var.c(z, 1.0f);
            view.setEnabled(false);
            bm.W3(textView3, true, 0.9f, false, z);
            bm.W3(textView2, true, 0.9f, false, z);
            bm.W3(view, false, 1.0f, false, z);
            bm.W3(joVar, false, 0.9f, false, z);
            bm.W3(r10, false, 0.9f, false, z);
            bm.W3(textView, false, 0.9f, false, z);
            return;
        }
        pe0Var.c(z, 0.0f);
        view.setEnabled(true);
        ug2 ug2Var = this.B1;
        if (ug2Var == null || (c24Var = ug2Var.a) == null || !c24Var.a) {
            joVar.setText(fi6.M0(2131752206, null));
            if (chat != null && (tL_premium_boostsStatus = this.U1) != null && tL_premium_boostsStatus.level < gw1Var.getMessagesController().n4.o2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ip2 ip2Var = this.R1;
                if (ip2Var == null) {
                    ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
                    this.R1 = ip2Var;
                    ip2Var.n = 1;
                }
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fi6.G(gw1Var.getMessagesController().n4.o2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || joVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.W1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.W1 = null;
                }
                if (z3) {
                    this.V1 = z2 ? 1.0f : 0.0f;
                    joVar.setTranslationY((-bm.M(7.0f)) * this.V1);
                } else {
                    float f = this.V1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.W1 = ofFloat;
                    ofFloat.addUpdateListener(new h02(this, (byte) 12));
                    this.W1.addListener(new a8((byte) 20, (Object) this, z2));
                    this.W1.start();
                }
                bm.W3(textView3, false, 0.9f, false, z);
                bm.W3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                bm.W3(view, z5, 1.0f, false, z);
                bm.W3(joVar, z5, 0.9f, false, z);
                bm.V3(r10, z2, 0.9f, false, 0.7f, z, null);
                bm.W3(textView, z5, 0.9f, false, z);
            }
        } else {
            joVar.setText(fi6.M0(2131752173, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.W1;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        bm.W3(textView3, false, 0.9f, false, z);
        bm.W3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        bm.W3(view, z52, 1.0f, false, z);
        bm.W3(joVar, z52, 0.9f, false, z);
        bm.V3(r10, z2, 0.9f, false, 0.7f, z, null);
        bm.W3(textView, z52, 0.9f, false, z);
    }

    @Override // vy0
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent == null || !E0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.q1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // vy0
    public final void a0(float f) {
        tm5 tm5Var = this.J1;
        if (tm5Var != null) {
            tm5Var.a();
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.n4) {
            ov7.f(this.a).d(new eg2(this, (byte) 0));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        ov7.e().n(this, ov7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z = this.D1;
        boolean z2 = this.p1;
        v0c A0 = (z || this.C1 == z2) ? null : A0();
        if (!this.D1) {
            ew1 ew1Var = this.n1;
            TLRPC.WallPaper wallPaper = ew1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            ew1Var.r(this.o1, wallPaper, A0 == null, Boolean.valueOf(z2), false);
        }
        if (this.C1 != z2) {
            uxb y0 = vxb.I.o() == z2 ? vxb.I : y0(z2);
            if (this.Y1) {
                N0(y0);
            } else {
                vxb.q(y0, false, z2);
            }
        }
        this.Y1 = false;
        M0(A0);
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.E0 != -1 || this.F0 == (u0 = vxb.u0(vxb.c5, this.H0))) {
                return;
            }
            this.F0 = u0;
            bm.r3(this, u0, false, null);
            bm.l3(this, ((double) bm.B(u0)) > 0.721d);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        B0();
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        hh2 e = hh2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ov7.e().b(this, ov7.n4);
        this.D1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            F0();
        } else {
            G0(e.d(7));
        }
        if (this.q1.h() == null || doa.a1 <= 0 || this.q1.h().self) {
            return;
        }
        doa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", doa.a1).apply();
        tm5 tm5Var = new tm5(9, this.q1.getResourceProvider(), getContext(), false);
        this.J1 = tm5Var;
        tm5Var.setVisibility(4);
        this.J1.setShowingDuration(5000L);
        this.J1.setBottomOffset(-bm.M(8.0f));
        boolean z = this.C1;
        tm5 tm5Var2 = this.J1;
        if (z) {
            tm5Var2.setText(bm.V2(fi6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
        } else {
            tm5Var2.setText(bm.V2(fi6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
        }
        bm.g3(new eg2(this, b), 1500L);
        this.c.addView(this.J1, x2f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.c5));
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
    public final void z0(boolean z) {
        long j;
        TLRPC.ChatTheme chatTheme;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z2;
        char c;
        TLRPC.User h;
        boolean z3;
        if (this.S1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.U1;
        byte b = 1;
        gw1 gw1Var = this.q1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < gw1Var.getMessagesController().n4.o2.f()) {
            gw1Var.getMessagesController().G0().b(gw1Var.a(), this.U1, new fg2(this, b));
            return;
        }
        c24 c24Var = this.B1.a;
        e41 e41Var = null;
        if (c24Var != this.L1) {
            TLRPC.ChatTheme chatTheme2 = !c24Var.a ? c24Var.d : null;
            if (c24Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) hh2.e(c24Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) c24Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = c24Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                dk.k0(getContext(), this.H0, this.a, tL_starGiftUnique, j, new eg2(this, b));
                                return;
                            }
                            hh2.e(this.a).a(gw1Var.a(), false, false);
                            hh2.e(this.a).q(gw1Var.a(), czb.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
                            boolean z4 = this.C1;
                            boolean z5 = this.p1;
                            v0c A0 = z4 != z5 ? A0() : null;
                            z2 = c24Var.a;
                            ew1 ew1Var = this.n1;
                            if (z2) {
                                c = 0;
                                ew1Var.r(null, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                ew1Var.r(c24Var, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            }
                            M0(A0);
                            this.D1 = true;
                            h = gw1Var.h();
                            if (h != null && !h.self) {
                                z3 = c24Var.a;
                                gdb gdbVar = new gdb(getContext(), null, 1, -1, c24Var.e(), gw1Var.getResourceProvider());
                                gdbVar.c.setVisibility(8);
                                String str = h.first_name;
                                TextView textView = gdbVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    ms9.q("ThemeAlsoAppliedForHint", null, 2131743745, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    ms9.q("ThemeAlsoDisabledForHint", null, 2131743744, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                e41Var = e41.g(gw1Var, gdbVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    hh2.e(this.a).a(gw1Var.a(), false, false);
                    hh2.e(this.a).q(gw1Var.a(), czb.c(chatTheme2), chatTheme2, true);
                    if (E0()) {
                    }
                    boolean z42 = this.C1;
                    boolean z52 = this.p1;
                    if (z42 != z52) {
                    }
                    z2 = c24Var.a;
                    ew1 ew1Var2 = this.n1;
                    if (z2) {
                    }
                    M0(A0);
                    this.D1 = true;
                    h = gw1Var.h();
                    if (h != null) {
                        z3 = c24Var.a;
                        gdb gdbVar2 = new gdb(getContext(), null, 1, -1, c24Var.e(), gw1Var.getResourceProvider());
                        gdbVar2.c.setVisibility(8);
                        String str2 = h.first_name;
                        TextView textView2 = gdbVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        e41Var = e41.g(gw1Var, gdbVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = c24Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            hh2.e(this.a).a(gw1Var.a(), false, false);
            hh2.e(this.a).q(gw1Var.a(), czb.c(chatTheme2), chatTheme2, true);
            if (E0()) {
            }
            boolean z422 = this.C1;
            boolean z522 = this.p1;
            if (z422 != z522) {
            }
            z2 = c24Var.a;
            ew1 ew1Var22 = this.n1;
            if (z2) {
            }
            M0(A0);
            this.D1 = true;
            h = gw1Var.h();
            if (h != null) {
            }
        }
        dismiss();
        if (e41Var != null) {
            e41Var.j();
        }
    }
}
