// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xc0 extends e {
    public static final int[][] f0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] g0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public q11 I;
    public tc0 J;
    public nc1 K;
    public boolean L;
    public ValueAnimator M;
    public float N;
    public final Paint O;
    public int P;
    public boolean Q;
    public kc0 R;
    public final hu5 S;
    public boolean T;
    public TextView U;
    public TextView V;
    public final ju5 W;
    public int X;
    public final Paint Y;
    public w19 Z;
    public oc0 a;
    public fva a0;
    public qc0 b;
    public xm0 b0;
    public int c;
    public float c0;
    public int d;
    public final pv2 d0;
    public View e;
    public sc0 e0;
    public boolean f;
    public boolean h;
    public boolean n;
    public syb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public o61 y;

    public xc0(ju5 ju5Var, hu5 hu5Var) {
        super(null);
        this.O = new Paint();
        this.Q = true;
        this.Y = new Paint();
        this.c0 = -1.0f;
        this.d0 = new pv2(this);
        this.W = ju5Var;
        this.S = hu5Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ii6.M0(2131746922, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        cva cvaVar = this.simpleActionBar;
        byte b = 2;
        hu5 hu5Var = this.S;
        fva C = cvaVar.C(1, (hu5Var == null || hu5Var.c != 2) ? ii6.M0(2131745153, null) : ii6.M0(2131743964, null), null, null);
        this.a0 = C;
        byte b2 = 0;
        C.a(true, false);
        this.a0.c(false, false);
        this.r = new syb(b, getParentActivity(), this);
        nc0 nc0Var = new nc0(this, context);
        gzb.h(eyb.U6, null, nc0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, bm.m, 0, 0);
        this.r.setOrientation(1);
        syb sybVar = this.r;
        oc0 oc0Var = new oc0(this, getParentActivity(), nc0Var);
        this.a = oc0Var;
        sybVar.addView(oc0Var);
        TextView textView = new TextView(getParentActivity());
        this.V = textView;
        textView.setText(ii6.M0(2131752098, null));
        TextView textView2 = this.V;
        int i = eyb.s6;
        gzb.X(textView2, i, null);
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.r.addView(this.V, j3f.t(-1, -2, 0, 21, 10, 21, 10));
        pc0 pc0Var = new pc0(this, getParentActivity());
        tc0 tc0Var = new tc0(this, getParentActivity());
        this.J = tc0Var;
        pc0Var.addView(tc0Var);
        this.r.addView(pc0Var, j3f.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.U = textView3;
        textView3.setText(ii6.M0(2131752090, null));
        gzb.X(this.U, i, null);
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.r.addView(this.U, j3f.t(-1, -2, 0, 21, 18, 21, 10));
        qc0 qc0Var = new qc0(this, this, getParentActivity(), getThemedColor(eyb.A6));
        this.b = qc0Var;
        qc0Var.S = true;
        qc0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, j3f.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        nc0Var.addView(this.r, j3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.y = o61Var;
        o61Var.f();
        this.y.d.r(false, false);
        byte b3 = this.W.W;
        if (b3 == 1) {
            this.s = ii6.M0(2131745173, null);
        } else if (b3 == 3) {
            this.s = ii6.M0(2131745170, null);
        } else if (b3 == 2) {
            this.s = ii6.M0(2131745159, null);
        } else if (hu5Var == null || hu5Var.c != 2) {
            this.s = ii6.M0(2131745157, null);
        } else {
            this.s = ii6.M0(2131743964, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_lock2, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 15));
        this.E = new FrameLayout(context);
        nc0Var.addView(this.y, j3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        nc0Var.addView(this.E, j3f.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        w19 w19Var = new w19(this.glassEngine, baseSimpleGlass);
        this.Z = w19Var;
        w19Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.Z.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(nc0Var, this.simpleActionBar, this.resourceProvider);
        cva cvaVar2 = this.simpleActionBar;
        w19 w19Var2 = this.Z;
        tm0 tm0Var = w19Var2.e;
        k55 k55Var = w19Var2.f;
        cvaVar2.B0 = tm0Var;
        cvaVar2.C0 = k55Var;
        cvaVar2.setBackground(null);
        this.b0 = s4e.l(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.d0);
        baseSimpleGlass.p = new jc0(this, b2);
        v0();
        nc0Var.addView(this.e, j3f.c(-1.0f, -1));
        nc1 nc1Var = new nc1(nc0Var);
        this.K = nc1Var;
        nc1Var.h = new hc0(this, b2);
        nc0Var.setClipToPadding(false);
        this.fragmentView = nc0Var;
        return nc0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (bm.B(r4) > 0.721f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (bm.B(eyb.v0(null, eyb.U6, false)) <= 0.721f) goto L24;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isLightStatusBar() {
        oc0 oc0Var = this.a;
        boolean z = true;
        if (oc0Var != null && (oc0Var.w || (oc0Var.x >= 0.0f && oc0Var.h != null))) {
            sc0 sc0Var = oc0Var.h;
            int i = sc0Var.c;
            int i2 = sc0Var.d;
            if (i2 != 0) {
                i = hp2.f(0.5f, i, i2);
            }
            int i3 = sc0Var.e;
            if (i3 != 0) {
                i = hp2.f(0.5f, i, i3);
            }
            int i4 = sc0Var.f;
            if (i4 != 0) {
                i = hp2.f(0.5f, i, i4);
            }
        }
        kc0 kc0Var = this.R;
        if (kc0Var != null) {
            bm.o3(kc0Var, z);
        }
        return z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void l0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final boolean m0() {
        if (glc.h(this.currentAccount).p()) {
            return false;
        }
        oc0 oc0Var = this.a;
        sc0 sc0Var = oc0Var.h;
        return (sc0Var != null && sc0Var.b) || oc0Var.n;
    }

    public final void n0() {
        int i;
        File file;
        uu6 uu6Var;
        if (this.a.getImageReceiver() == null || !this.a.getImageReceiver().C()) {
            return;
        }
        byte b = 1;
        if (m0()) {
            new m41(this.E, this.resourceProvider).Q(R.raw.star_premium_2, 36, bm.Q2(ii6.M0(2131746709, null), -1, 2, new hc0(this, b), null)).j();
            return;
        }
        q11 q11Var = this.I;
        if (q11Var != null) {
            oc0 oc0Var = this.a;
            sc0 sc0Var = oc0Var.h;
            long j = oc0Var.a;
            TLRPC.Document document = oc0Var.b;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) q11Var.b;
            xc0 xc0Var = (xc0) q11Var.c;
            boolean z = ChatAttachAlertPhotoLayout.W1;
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
            hashMap.clear();
            Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            k75 k75Var = new k75();
            if (sc0Var != null) {
                i = 0;
                k75Var.d(sc0Var.c, sc0Var.d, sc0Var.e, sc0Var.f);
            } else {
                i = 0;
                int[] iArr = f0[0];
                k75Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            k75Var.b(0.0f, 0.0f, 800.0f, 800.0f);
            canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, k75Var.c);
            File A = xf4.A(4);
            StringBuilder sb = new StringBuilder();
            byte b2 = 4;
            sb.append(hoa.p());
            sb.append("avatar_background.png");
            File file2 = new File(A, sb.toString());
            try {
                file2.createNewFile();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(byteArray);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            ImageReceiver imageReceiver = oc0Var.getImageReceiver();
            if (imageReceiver.m() != null) {
                Bitmap p = imageReceiver.m().p();
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.f0(p);
                imageReceiver2.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver2.q0(72);
                imageReceiver2.h(canvas, null);
                imageReceiver2.f();
                p.recycle();
                file = file2;
            } else {
                if (imageReceiver.y() != null) {
                    file = file2;
                    imageReceiver.y().J(0, false, true);
                } else {
                    file = file2;
                }
                imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver.q0(72);
                imageReceiver.h(canvas, null);
            }
            File file3 = new File(xf4.A(4), hoa.p() + "avatar_background.png");
            try {
                file3.createNewFile();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                fileOutputStream2.write(byteArray2);
                fileOutputStream2.flush();
                fileOutputStream2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (oc0Var.getImageReceiver().m() == null && oc0Var.getImageReceiver().y() == null) {
                uu6Var = new uu6(0, file3.getPath(), 0, false, 0, 0);
            } else {
                uu6Var = new uu6(0, file.getPath(), 0, false, 0, 0);
                uu6Var.c = file3.getPath();
                if (oc0Var.a != 0) {
                    TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                    tL_videoSizeEmojiMarkup.emoji_id = oc0Var.a;
                    tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(oc0Var.h.c));
                    int i2 = oc0Var.h.d;
                    if (i2 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                    }
                    int i3 = oc0Var.h.e;
                    if (i3 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                    }
                    int i4 = oc0Var.h.f;
                    if (i4 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                    }
                    uu6Var.S = tL_videoSizeEmojiMarkup;
                } else if (oc0Var.b != null) {
                    TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                    TLRPC.Document document2 = oc0Var.b;
                    tL_videoSizeStickerMarkup.sticker_id = document2.id;
                    tL_videoSizeStickerMarkup.stickerset = bb7.j1(document2);
                    tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(oc0Var.h.c));
                    int i5 = oc0Var.h.d;
                    if (i5 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                    }
                    int i6 = oc0Var.h.e;
                    if (i6 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                    }
                    int i7 = oc0Var.h.f;
                    if (i7 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                    }
                    uu6Var.S = tL_videoSizeStickerMarkup;
                }
                zoc zocVar = new zoc();
                uu6Var.s = zocVar;
                zocVar.o = file.getPath();
                zoc zocVar2 = uu6Var.s;
                zocVar2.k = 800;
                zocVar2.l = 800;
                zocVar2.h = 800;
                zocVar2.i = 800;
                zocVar2.I = true;
                zocVar2.m = -1;
                zocVar2.t = true;
                zocVar2.a = 0L;
                zocVar2.d = 0.0f;
                zocVar2.b = oc0Var.getDuration();
                zoc zocVar3 = uu6Var.s;
                zocVar3.n = 30;
                zocVar3.c = 0L;
                long j2 = zocVar3.b;
                zocVar3.q = (int) ((j2 / 1000.0f) * 115200.0f);
                zocVar3.r = j2;
                xoc xocVar = new xoc();
                xocVar.a = (byte) 0;
                if (document == null) {
                    document = qm.e(glc.t0, j);
                }
                if (document != null) {
                    xocVar.q = 560;
                    xocVar.r = 560;
                    xocVar.f = 0.7f;
                    xocVar.g = 0.7f;
                    xocVar.c = 0.15f;
                    xocVar.d = 0.15f;
                    xocVar.B = document;
                    xocVar.C = null;
                    xf4.H(glc.t0);
                    xocVar.j = xf4.L(document, null, true, true).getAbsolutePath();
                    xocVar.s = 0.13f;
                    if (bb7.M2(document, true) || bb7.Q4(document)) {
                        boolean M2 = bb7.M2(document, true);
                        byte b3 = xocVar.b;
                        if (M2) {
                            b2 = 1;
                        }
                        xocVar.b = (byte) (b3 | b2);
                    }
                    if (bb7.D4(document)) {
                        xocVar.l = -1;
                        xocVar.b = (byte) (xocVar.b | 8);
                    }
                    uu6Var.s.G = new ArrayList();
                    uu6Var.s.G.add(xocVar);
                }
            }
            hashMap.put(-1, uu6Var);
            ChatAttachAlertPhotoLayout.Z1.add(-1);
            b32Var.d3.C1(7, true, false, 0, 0, 0L, b32Var.w0(), false, 0L);
            if (!xc0Var.Q) {
                e eVar = b32Var.k1;
                if (eVar != null) {
                    eVar.removeSelfFromStack();
                }
                xc0Var.finishFragment();
            }
        }
        if (this.Q) {
            finishFragment();
        }
    }

    public final void o0(boolean z, boolean z2, boolean z3) {
        if (this.T) {
            return;
        }
        l0();
        byte b = 2;
        byte b2 = 1;
        this.H = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        if (z2) {
            this.a.x = this.F;
            sv7.e().k(sv7.w4, new Object[0]);
        }
        this.H.addUpdateListener(new k30(b2, this, z2));
        this.H.addListener(new y5(this, z, z2, b));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(f73.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(f73.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ii6.M0(2131746920, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = ii6.M0(2131751364, null);
            alertDialog$Builder.j(ii6.M0(2131747222, null), new ic0(this, b));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            showDialog(deVar);
            deVar.i();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        View view = this.fragmentView;
        if (view != null) {
            view.setPadding(0, 0, 0, Math.max(i4, this.X));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pdd onInsetsInternal(View view, pdd pddVar) {
        this.X = pddVar.a.f(8).d;
        return super.onInsetsInternal(view, pddVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), getClassGuid());
    }

    public final void p0(boolean z, long j, TLRPC.Document document) {
        oc0 oc0Var = this.a;
        oc0Var.a = j;
        oc0Var.b = document;
        vc0 vc0Var = oc0Var.c;
        if (j == 0) {
            vc0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(tt5.b(document), "100_100", null, null, ls3.f(document, eyb.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            vc0Var.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().J(0, false, true);
        }
        this.n = true;
        u0();
    }

    public final void q0(boolean z, float f) {
        this.F = f;
        float f2 = ((this.d - this.c) - bm.m) * f;
        if (this.N == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            this.a.setExpanded(f > 0.5f);
        }
    }

    public final void r0(long j) {
        oc0 oc0Var = this.a;
        if (oc0Var == null) {
            return;
        }
        sc0 sc0Var = new sc0();
        int[] iArr = f0[0];
        sc0Var.c = iArr[0];
        sc0Var.d = iArr[1];
        sc0Var.e = iArr[2];
        sc0Var.f = iArr[3];
        oc0Var.b(sc0Var, false);
        u0();
        oc0 oc0Var2 = this.a;
        oc0Var2.a = j;
        oc0Var2.c.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, j));
        this.J.G1(sc0Var);
        this.b.setForUser(false);
    }

    public final void s0(zc0 zc0Var) {
        sc0 backgroundGradient = zc0Var.getBackgroundGradient();
        oc0 oc0Var = this.a;
        if (oc0Var == null) {
            return;
        }
        oc0Var.b(backgroundGradient, false);
        u0();
        if (zc0Var.getAnimatedEmoji() != null) {
            long h = zc0Var.getAnimatedEmoji().h();
            oc0 oc0Var2 = this.a;
            oc0Var2.a = h;
            oc0Var2.c.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, h));
        }
        this.J.G1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void t0(TLRPC.VideoSize videoSize) {
        sc0 sc0Var = new sc0();
        sc0Var.c = hp2.o(videoSize.background_colors.get(0).intValue(), sv7.d4);
        sc0Var.d = videoSize.background_colors.size() > 1 ? hp2.o(videoSize.background_colors.get(1).intValue(), sv7.d4) : 0;
        sc0Var.e = videoSize.background_colors.size() > 2 ? hp2.o(videoSize.background_colors.get(2).intValue(), sv7.d4) : 0;
        sc0Var.f = videoSize.background_colors.size() > 3 ? hp2.o(videoSize.background_colors.get(3).intValue(), sv7.d4) : 0;
        this.a.b(sc0Var, false);
        u0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            p0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = qy6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i = 0; i < n0.documents.size(); i++) {
                    if (n0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i);
                    }
                }
            }
            p0(false, 0L, document);
        }
        this.J.G1(sc0Var);
        this.b.setForUser(true);
    }

    public final void u0() {
        boolean m0 = m0();
        if (this.x != m0) {
            o61 o61Var = this.y;
            this.x = m0;
            o61Var.i(m0 ? this.w : this.s, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        oc0 oc0Var;
        w19 w19Var = this.Z;
        if (w19Var == null || (oc0Var = this.a) == null) {
            return;
        }
        float f = this.T ? 0.0f : oc0Var.s.c * (1.0f - this.N);
        float f2 = 1.0f - f;
        if (this.c0 != f2) {
            this.c0 = f2;
            if (w19Var.n != f2) {
                w19Var.n = f2;
                w19Var.b();
            }
            this.simpleActionBar.c0(hp2.f(f, getThemedColor(eyb.A6), -1), false);
            this.simpleActionBar.g0();
        }
        this.a0.c(f > 0.5f, true);
    }
}
