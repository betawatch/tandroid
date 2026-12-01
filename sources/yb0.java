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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yb0 extends e {
    public static final int[][] d0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] e0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public a I;
    public t01 J;
    public ub0 K;
    public nb1 L;
    public boolean M;
    public ValueAnimator N;
    public float O;
    public final Paint P;
    public int Q;
    public boolean R;
    public r7 S;
    public kb0 T;
    public final xq5 U;
    public boolean V;
    public TextView W;
    public TextView X;
    public final zq5 Y;
    public tb0 Z;
    public pb0 a;
    public boolean a0;
    public rb0 b;
    public float b0;
    public int c;
    public ValueAnimator c0;
    public int d;
    public View e;
    public boolean f;
    public boolean h;
    public boolean n;
    public qtb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public o51 y;

    public yb0(zq5 zq5Var, xq5 xq5Var) {
        super(null);
        this.P = new Paint();
        this.R = true;
        this.a0 = false;
        this.b0 = 0.0f;
        this.Y = zq5Var;
        this.U = xq5Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.hasOwnBackground = true;
        this.actionBar.setBackgroundDrawable(null);
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(true);
        a aVar = this.actionBar;
        int i = ctb.G6;
        aub.l(aVar, 5, i, null);
        aub.l(this.actionBar, 1, i, null);
        aub.l(this.actionBar, 3, ctb.i6, null);
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ve6.M0(2131746999, null));
        this.actionBar.setActionBarMenuOnItemClick(new nb0(this, (byte) 0));
        this.actionBar.getTitleTextView().setAlpha(0.0f);
        a aVar2 = new a(getParentActivity(), null);
        this.I = aVar2;
        aVar2.setCastShadows(false);
        this.I.setAddToContainer(false);
        this.I.setOccupyStatusBar(true);
        this.I.setClipChildren(false);
        int o = yn2.o(-1, 60);
        this.I.L(-1, false);
        this.I.setBackButtonDrawable(new qd0(false));
        this.I.setAllowOverlayTitle(false);
        this.I.K(o, false);
        r6 x = this.I.x();
        x.setClipChildren(false);
        byte b2 = 2;
        xq5 xq5Var = this.U;
        r7 e = x.e(1, (xq5Var == null || xq5Var.c != 2) ? ve6.M0(2131745239, null) : ve6.M0(2131744053, null));
        this.S = e;
        e.setBackground(ctb.f0(o, 3, -1));
        this.I.setActionBarMenuOnItemClick(new nb0(this, (byte) 1));
        this.r = new qtb(b2, getParentActivity(), this);
        ob0 ob0Var = new ob0(this, context);
        ob0Var.setFitsSystemWindows(true);
        aub.h(ctb.a7, null, ob0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, gl.m, 0, 0);
        this.r.setOrientation(1);
        qtb qtbVar = this.r;
        pb0 pb0Var = new pb0(this, getParentActivity(), ob0Var);
        this.a = pb0Var;
        qtbVar.addView(pb0Var);
        TextView textView = new TextView(getParentActivity());
        this.X = textView;
        textView.setText(ve6.M0(2131752096, null));
        TextView textView2 = this.X;
        int i2 = ctb.y6;
        aub.X(textView2, i2, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, uxe.t(-1, -2, 0, 21, 10, 21, 10));
        qb0 qb0Var = new qb0(this, getParentActivity());
        ub0 ub0Var = new ub0(this, getParentActivity());
        this.K = ub0Var;
        qb0Var.addView(ub0Var);
        this.r.addView(qb0Var, uxe.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.W = textView3;
        textView3.setText(ve6.M0(2131752088, null));
        aub.X(this.W, i2, null);
        this.W.setTextSize(1, 14.0f);
        this.W.setGravity(17);
        this.r.addView(this.W, uxe.t(-1, -2, 0, 21, 18, 21, 10));
        rb0 rb0Var = new rb0(this, this, getParentActivity(), getThemedColor(i));
        this.b = rb0Var;
        rb0Var.S = true;
        rb0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, uxe.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        ob0Var.addView(this.r, uxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.y = o51Var;
        o51Var.f();
        this.y.d.r(false, false);
        byte b3 = this.Y.W;
        if (b3 == 1) {
            this.s = ve6.M0(2131745259, null);
        } else if (b3 == 3) {
            this.s = ve6.M0(2131745256, null);
        } else if (b3 == 2) {
            this.s = ve6.M0(2131745245, null);
        } else if (xq5Var == null || xq5Var.c != 2) {
            this.s = ve6.M0(2131745243, null);
        } else {
            this.s = ve6.M0(2131744053, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new zn2(R.drawable.msg_mini_lock2, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 14));
        this.E = new FrameLayout(context);
        ob0Var.addView(this.y, uxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        ob0Var.addView(this.E, uxe.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        ob0Var.addView(this.actionBar);
        ob0Var.addView(this.I);
        ob0Var.addView(this.e, uxe.c(-1.0f, -1));
        nb1 nb1Var = new nb1(ob0Var);
        this.L = nb1Var;
        nb1Var.h = new ib0(this, b);
        this.fragmentView = ob0Var;
        return ob0Var;
    }

    public final void g0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final void h0() {
        if (getParentActivity() == null) {
            return;
        }
        if (!this.n) {
            finishFragment();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ve6.M0(2131746997, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = ve6.M0(2131751362, null);
        alertDialog$Builder.j(ve6.M0(2131747299, null), new jb0(this, (byte) 1));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        showDialog(hdVar);
        hdVar.h();
    }

    public final boolean i0() {
        if (bgc.h(this.currentAccount).p()) {
            return false;
        }
        pb0 pb0Var = this.a;
        tb0 tb0Var = pb0Var.h;
        return (tb0Var != null && tb0Var.b) || pb0Var.n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (gl.B(r5) > 0.721f) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x004e, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004c, code lost:
    
        if (gl.B(ctb.w0(null, ctb.a7, false)) > 0.721f) goto L24;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isLightStatusBar() {
        boolean z;
        pb0 pb0Var = this.a;
        if (pb0Var != null && (pb0Var.w || (pb0Var.x >= 0.0f && pb0Var.h != null))) {
            tb0 tb0Var = pb0Var.h;
            int i = tb0Var.c;
            int i2 = tb0Var.d;
            if (i2 != 0) {
                i = yn2.f(0.5f, i, i2);
            }
            int i3 = tb0Var.e;
            if (i3 != 0) {
                i = yn2.f(0.5f, i, i3);
            }
            int i4 = tb0Var.f;
            if (i4 != 0) {
                i = yn2.f(0.5f, i, i4);
            }
        }
        if (this.a0 != z) {
            this.a0 = z;
            if (this.actionBar.getAlpha() == 0.0f) {
                n0(z ? 0.0f : 1.0f);
            } else {
                ValueAnimator valueAnimator = this.c0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.c0.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 0.0f : 1.0f);
                this.c0 = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 11));
                this.c0.setDuration(150L).start();
            }
        }
        kb0 kb0Var = this.T;
        if (kb0Var != null) {
            gl.m3(kb0Var, z);
        }
        return z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0() {
        int i;
        File file;
        sr6 sr6Var;
        if (this.a.getImageReceiver() == null || !this.a.getImageReceiver().C()) {
            return;
        }
        byte b = 1;
        if (i0()) {
            new p31(this.E, this.resourceProvider).Q(R.raw.star_premium_2, 36, gl.O2(ve6.M0(2131746786, null), -1, 2, new ib0(this, b), null)).j();
            return;
        }
        t01 t01Var = this.J;
        if (t01Var != null) {
            pb0 pb0Var = this.a;
            tb0 tb0Var = pb0Var.h;
            long j = pb0Var.a;
            TLRPC.Document document = pb0Var.b;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) t01Var.b;
            yb0 yb0Var = (yb0) t01Var.c;
            boolean z = ChatAttachAlertPhotoLayout.J1;
            j22 j22Var = chatAttachAlertPhotoLayout.d;
            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
            hashMap.clear();
            Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            e45 e45Var = new e45();
            if (tb0Var != null) {
                i = 0;
                e45Var.d(tb0Var.c, tb0Var.d, tb0Var.e, tb0Var.f);
            } else {
                i = 0;
                int[] iArr = d0[0];
                e45Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            e45Var.b(0.0f, 0.0f, 800.0f, 800.0f);
            canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, e45Var.c);
            File A = vd4.A(4);
            StringBuilder sb = new StringBuilder();
            byte b2 = 4;
            sb.append(vja.p());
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
            ImageReceiver imageReceiver = pb0Var.getImageReceiver();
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
                    imageReceiver.y().I(0, false, true);
                } else {
                    file = file2;
                }
                imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver.q0(72);
                imageReceiver.h(canvas, null);
            }
            File file3 = new File(vd4.A(4), vja.p() + "avatar_background.png");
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
            if (pb0Var.getImageReceiver().m() == null && pb0Var.getImageReceiver().y() == null) {
                sr6Var = new sr6(0, file3.getPath(), 0, false, 0, 0);
            } else {
                sr6Var = new sr6(0, file.getPath(), 0, false, 0, 0);
                sr6Var.c = file3.getPath();
                if (pb0Var.a != 0) {
                    TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                    tL_videoSizeEmojiMarkup.emoji_id = pb0Var.a;
                    tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(pb0Var.h.c));
                    int i2 = pb0Var.h.d;
                    if (i2 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                    }
                    int i3 = pb0Var.h.e;
                    if (i3 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                    }
                    int i4 = pb0Var.h.f;
                    if (i4 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                    }
                    sr6Var.S = tL_videoSizeEmojiMarkup;
                } else if (pb0Var.b != null) {
                    TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                    TLRPC.Document document2 = pb0Var.b;
                    tL_videoSizeStickerMarkup.sticker_id = document2.id;
                    tL_videoSizeStickerMarkup.stickerset = a87.i1(document2);
                    tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(pb0Var.h.c));
                    int i5 = pb0Var.h.d;
                    if (i5 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                    }
                    int i6 = pb0Var.h.e;
                    if (i6 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                    }
                    int i7 = pb0Var.h.f;
                    if (i7 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                    }
                    sr6Var.S = tL_videoSizeStickerMarkup;
                }
                sjc sjcVar = new sjc();
                sr6Var.s = sjcVar;
                sjcVar.o = file.getPath();
                sjc sjcVar2 = sr6Var.s;
                sjcVar2.k = 800;
                sjcVar2.l = 800;
                sjcVar2.h = 800;
                sjcVar2.i = 800;
                sjcVar2.I = true;
                sjcVar2.m = -1;
                sjcVar2.t = true;
                sjcVar2.a = 0L;
                sjcVar2.d = 0.0f;
                sjcVar2.b = pb0Var.getDuration();
                sjc sjcVar3 = sr6Var.s;
                sjcVar3.n = 30;
                sjcVar3.c = 0L;
                long j2 = sjcVar3.b;
                sjcVar3.q = (int) ((j2 / 1000.0f) * 115200.0f);
                sjcVar3.r = j2;
                qjc qjcVar = new qjc();
                qjcVar.a = (byte) 0;
                if (document == null) {
                    document = vl.e(bgc.t0, j);
                }
                if (document != null) {
                    qjcVar.q = 560;
                    qjcVar.r = 560;
                    qjcVar.f = 0.7f;
                    qjcVar.g = 0.7f;
                    qjcVar.c = 0.15f;
                    qjcVar.d = 0.15f;
                    qjcVar.B = document;
                    qjcVar.C = null;
                    vd4.H(bgc.t0);
                    qjcVar.j = vd4.L(document, null, true, true).getAbsolutePath();
                    qjcVar.s = 0.13f;
                    if (a87.K2(document, true) || a87.N4(document)) {
                        boolean K2 = a87.K2(document, true);
                        byte b3 = qjcVar.b;
                        if (K2) {
                            b2 = 1;
                        }
                        qjcVar.b = (byte) (b3 | b2);
                    }
                    if (a87.B4(document)) {
                        qjcVar.l = -1;
                        qjcVar.b = (byte) (qjcVar.b | 8);
                    }
                    sr6Var.s.G = new ArrayList();
                    sr6Var.s.G.add(qjcVar);
                }
            }
            hashMap.put(-1, sr6Var);
            ChatAttachAlertPhotoLayout.M1.add(-1);
            j22Var.d3.z0(7, true, false, 0, 0, 0L, j22Var.w0(), false, 0L);
            if (!yb0Var.R) {
                e eVar = j22Var.k1;
                if (eVar != null) {
                    eVar.removeSelfFromStack();
                }
                yb0Var.finishFragment();
            }
        }
        if (this.R) {
            finishFragment();
        }
    }

    public final void k0(boolean z, boolean z2, boolean z3) {
        if (this.V) {
            return;
        }
        g0();
        byte b = 2;
        byte b2 = 1;
        this.H = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        if (z2) {
            this.a.x = this.F;
            nr7.e().k(nr7.u4, new Object[0]);
        }
        this.H.addUpdateListener(new n20(b2, this, z2));
        this.H.addListener(new y5(this, z, z2, b));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(q53.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(q53.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    public final void l0(boolean z, long j, TLRPC.Document document) {
        pb0 pb0Var = this.a;
        pb0Var.a = j;
        pb0Var.b = document;
        wb0 wb0Var = pb0Var.c;
        if (j == 0) {
            wb0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(jq5.b(document), "100_100", null, null, sq3.f(document, ctb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            wb0Var.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().I(0, false, true);
        }
        this.n = true;
        r0();
    }

    public final void m0(boolean z, float f) {
        this.F = f;
        float f2 = ((this.d - this.c) - gl.m) * f;
        if (this.O == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            this.a.setExpanded(f > 0.5f);
        }
    }

    public final void n0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            int f2 = yn2.f(f, -16777216, -1);
            int o = yn2.o(f2, 60);
            this.I.L(f2, false);
            this.S.setBackground(ctb.f0(o, 3, -1));
        }
    }

    public final void o0(long j) {
        pb0 pb0Var = this.a;
        if (pb0Var == null) {
            return;
        }
        tb0 tb0Var = new tb0();
        int[] iArr = d0[0];
        tb0Var.c = iArr[0];
        tb0Var.d = iArr[1];
        tb0Var.e = iArr[2];
        tb0Var.f = iArr[3];
        pb0Var.b(tb0Var, false);
        r0();
        pb0 pb0Var2 = this.a;
        pb0Var2.a = j;
        pb0Var2.c.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, j));
        this.K.F1(tb0Var);
        this.b.setForUser(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ve6.M0(2131746997, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = ve6.M0(2131751362, null);
            alertDialog$Builder.j(ve6.M0(2131747299, null), new jb0(this, b));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            showDialog(hdVar);
            hdVar.h();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), getClassGuid());
    }

    public final void p0(ac0 ac0Var) {
        tb0 backgroundGradient = ac0Var.getBackgroundGradient();
        pb0 pb0Var = this.a;
        if (pb0Var == null) {
            return;
        }
        pb0Var.b(backgroundGradient, false);
        r0();
        if (ac0Var.getAnimatedEmoji() != null) {
            long h = ac0Var.getAnimatedEmoji().h();
            pb0 pb0Var2 = this.a;
            pb0Var2.a = h;
            pb0Var2.c.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, h));
        }
        this.K.F1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void q0(TLRPC.VideoSize videoSize) {
        tb0 tb0Var = new tb0();
        tb0Var.c = yn2.o(videoSize.background_colors.get(0).intValue(), nr7.d4);
        tb0Var.d = videoSize.background_colors.size() > 1 ? yn2.o(videoSize.background_colors.get(1).intValue(), nr7.d4) : 0;
        tb0Var.e = videoSize.background_colors.size() > 2 ? yn2.o(videoSize.background_colors.get(2).intValue(), nr7.d4) : 0;
        tb0Var.f = videoSize.background_colors.size() > 3 ? yn2.o(videoSize.background_colors.get(3).intValue(), nr7.d4) : 0;
        this.a.b(tb0Var, false);
        r0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            l0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = ov6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i = 0; i < n0.documents.size(); i++) {
                    if (n0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i);
                    }
                }
            }
            l0(false, 0L, document);
        }
        this.K.F1(tb0Var);
        this.b.setForUser(true);
    }

    public final void r0() {
        boolean i0 = i0();
        if (this.x != i0) {
            o51 o51Var = this.y;
            this.x = i0;
            o51Var.i(i0 ? this.w : this.s, true, true);
        }
    }
}
