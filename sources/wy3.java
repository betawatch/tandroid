// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuffColorFilter;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wy3 extends ny0 implements fq7 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final un F1;
    public final o53 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final m62 m1;
    public final oy3 n1;
    public final py3 o1;
    public final mx p1;
    public xc q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final xm8 v1;
    public final z85 w1;
    public final ox6 x1;
    public final qh2 y1;
    public o8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wy3(e eVar, Context context, ave aveVar, ArrayList arrayList) {
        super(1, r4, context, false);
        ave resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? aveVar : eVar.getResourceProvider();
        byte b = 1;
        this.D1 = -1;
        this.E1 = -1;
        this.G1 = new o53((Object) this, (byte) 5);
        this.H1 = -1;
        this.I1 = false;
        this.L1 = true;
        this.l1 = eVar;
        D();
        if (arrayList != null) {
            this.A1 = arrayList.size() > 1;
        }
        this.n1 = new oy3(this, this.a, arrayList);
        float M = pm.M(32.0f);
        float M2 = pm.M(3.5f);
        int i = eve.xi;
        this.y1 = new qh2(M, M2, eve.u0(i, this.K0));
        py3 py3Var = new py3(this, context);
        this.o1 = py3Var;
        this.b = py3Var;
        this.m1 = new m62(context, (byte) 8);
        mx mxVar = new mx(this, context, this.K0);
        this.p1 = mxVar;
        this.F1 = new un(0.0f, mxVar, 0L, 1250L, q33.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, pm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        mxVar.setWillNotDraw(false);
        mxVar.setSelectorRadius(pm.M(6.0f));
        fwe.l(mxVar, 20, eve.c6, resourceProvider);
        mxVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(this.A1 ? 8.0f : 68.0f));
        z85 z85Var = new z85(8);
        this.w1 = z85Var;
        mxVar.setLayoutManager(z85Var);
        byte b2 = 7;
        mxVar.i(new ys(this, b2));
        mxVar.l(new un2(this, (byte) 10));
        d62 d62Var = new d62(this, arrayList, eVar, resourceProvider);
        mxVar.setOnItemClickListener(d62Var);
        mxVar.setOnItemLongClickListener(new ju3(this, context, b));
        mxVar.setOnTouchListener(new h8(this, d62Var, (byte) 4));
        z85Var.j1(false);
        z85Var.O = new rv(this, b2);
        this.x1 = new ox6(mxVar, z85Var);
        this.b.addView(mxVar, f2i.e(-1, -1, 51));
        View view = new View(context);
        this.r1 = view;
        fwe.h(eve.P5, null, view);
        this.b.addView(view, f2i.a(-1.0f, 1.0f / pm.p, 80));
        view.setTranslationY(-pm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        fwe.h(eve.b5, this.K0, frameLayout);
        this.b.addView(frameLayout, f2i.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.t1 = textView;
        textView.setVisibility(8);
        km9 e = wue.e(eve.u0(i, this.K0), 24.0f);
        bwe M3 = fwe.M(i);
        bwe e2 = fwe.e(i);
        ave aveVar2 = this.K0;
        textView.setBackground(e);
        fwe.j(textView, e, M3, e2, aveVar2);
        fwe.X(textView, eve.Bi, this.K0);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        bai.b(textView, 0.02f, 1.2f);
        TextView m = qm8.m(frameLayout, textView, f2i.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.u1 = m;
        m.setVisibility(8);
        int i3 = eve.k7;
        km9 W = eve.W(eve.u0(i3, this.K0) & 268435455, 0, 0);
        bwe g = fwe.g(i3, 15);
        ave aveVar3 = this.K0;
        m.setBackground(W);
        fwe.j(m, W, null, g, aveVar3);
        fwe.X(m, i3, this.K0);
        m.setTypeface(pm.o());
        m.setGravity(17);
        m.setClickable(true);
        frameLayout.addView(m, f2i.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        xm8 xm8Var = new xm8(this.K0, context, false);
        this.v1 = xm8Var;
        xm8Var.b(md6.M0(2131743216, null), new af3(this, b2), false);
        xm8Var.setIcon(R.raw.unlock_icon);
        xm8Var.y.setClickable(true);
        frameLayout.addView(xm8Var, f2i.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final lo2 lo2Var, final mw3 mw3Var) {
        int currentAccount;
        final View fragmentView;
        uzc uzcVar = null;
        if (eVar == null) {
            currentAccount = yhf.w0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            final jpd jpdVar = tLObject instanceof jpd ? (jpd) tLObject : null;
            if (jpdVar != null) {
                uzcVar = jpdVar.set;
            } else if (tLObject instanceof uzc) {
                uzcVar = (uzc) tLObject;
            }
            final uzc uzcVar2 = uzcVar;
            if (uzcVar2 != null) {
                Runnable runnable = (Runnable) ut6.e0(i).X.f(uzcVar2.id);
                if (runnable != null) {
                    runnable.run();
                    if (lo2Var != null) {
                        lo2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                bde bdeVar = new bde();
                k5c k5cVar = new k5c();
                bdeVar.stickerset = k5cVar;
                k5cVar.id = uzcVar2.id;
                k5cVar.access_hash = uzcVar2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(bdeVar, new RequestDelegate() { // from class: ny3
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final bvb bvbVar) {
                        final uzc uzcVar3 = uzc.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final jpd jpdVar2 = jpdVar;
                        final int i2 = i;
                        final lo2 lo2Var2 = lo2Var;
                        final mw3 mw3Var2 = mw3Var;
                        pm.h3(new Runnable() { // from class: ly3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                uzc uzcVar4 = uzc.this;
                                int i3 = uzcVar4.masks ? 1 : uzcVar4.emojis ? 5 : 0;
                                bvb bvbVar2 = bvbVar;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                lo2 lo2Var3 = lo2Var2;
                                try {
                                    if (bvbVar2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = jpdVar2;
                                            w31.g(eVar3, new f1b(context, tLObject4 == null ? uzcVar4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof lpd) {
                                            ut6.e0(i4).E1(eVar3, true, i3, (lpd) tLObject3);
                                        }
                                        if (lo2Var3 != null) {
                                            lo2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), md6.M0(2131751028, null), 0).show();
                                        if (lo2Var3 != null) {
                                            lo2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (lo2Var3 != null) {
                                        lo2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                ut6.e0(i4).e1(i3, false, true, false, new ik3(mw3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void D0() {
        e eVar = this.l1;
        if (eVar != null) {
            new gn8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void E0() {
        final byte b;
        uzc uzcVar;
        if (this.s1 == null) {
            return;
        }
        oy3 oy3Var = this.n1;
        ArrayList arrayList = oy3Var.b == null ? new ArrayList() : new ArrayList(oy3Var.b);
        final byte b2 = 0;
        int i = 0;
        while (true) {
            b = 1;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == null) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        ut6 e0 = ut6.e0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jpd jpdVar = (jpd) arrayList.get(i2);
            if (jpdVar != null && (uzcVar = jpdVar.set) != null) {
                if (e0.E0(uzcVar.id, true)) {
                    arrayList2.add(jpdVar);
                } else {
                    arrayList3.add(jpdVar);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        boolean z = oy3Var.a != null && arrayList.size() == oy3Var.a.size();
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new ds1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(q33.h);
            this.K1.start();
        }
        this.L1 = z;
        mx mxVar = this.p1;
        if (!z) {
            mxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int F = this.q1.F(this.H1);
            if (Math.abs(K0 - F) > 54) {
                int i3 = K0 < F ? 0 : 1;
                ox6 ox6Var = this.x1;
                ox6Var.b = i3;
                ox6Var.g(F, (pm.q.y / 2) - pm.M(170.0f), false, false);
            } else {
                mxVar.E0(F);
            }
            this.D1 = this.q1.F(this.H1);
            xc xcVar = this.q1;
            int i4 = this.H1;
            wy3 wy3Var = (wy3) xcVar.d;
            boolean z2 = wy3Var.B1;
            oy3 oy3Var2 = wy3Var.n1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = oy3Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (oy3Var2.c.length > 1) {
                    size = Math.min(wy3Var.w1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.E1 = i5;
            this.F1.f(true, 1.0f);
            mxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        xm8 xm8Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (!z3 || this.A1) {
            xm8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        xm8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(md6.G(((jpd) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(md6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: my3
                public final /* synthetic */ wy3 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r14v0, types: [boolean[], java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r8v7, types: [int[], java.io.Serializable] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jpd jpdVar2;
                    int i7;
                    boolean z4;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b2) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            int i9 = 0;
                            while (true) {
                                int size3 = arrayList5.size();
                                wy3 wy3Var2 = this.b;
                                if (i9 >= size3) {
                                    wy3Var2.B0(true);
                                    if (size2 <= 1) {
                                        wy3Var2.dismiss();
                                        break;
                                    }
                                } else {
                                    wy3.A0(wy3Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new lo2(wy3Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                    i9++;
                                }
                            }
                            break;
                        default:
                            wy3 wy3Var3 = this.b;
                            wy3Var3.dismiss();
                            e eVar = wy3Var3.l1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                ut6 e02 = ut6.e0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = e02.K;
                                if (!arrayList6.isEmpty() && (jpdVar2 = (jpd) b50.g(1, arrayList6)) != null) {
                                    uzc uzcVar2 = jpdVar2.set;
                                    int i10 = uzcVar2.masks ? 1 : uzcVar2.emojis ? 5 : 0;
                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                        ((jpd) arrayList6.get(i11)).set.archived = false;
                                    }
                                    ?? r8 = new int[arrayList6.size()];
                                    int i12 = 0;
                                    while (i12 < arrayListArr2[i10].size()) {
                                        jpd jpdVar3 = (jpd) arrayListArr2[i10].get(i12);
                                        int i13 = i8;
                                        while (true) {
                                            if (i13 < arrayList6.size()) {
                                                i7 = i8;
                                                z4 = z5;
                                                if (jpdVar3.set.id == ((jpd) arrayList6.get(i13)).set.id) {
                                                    r8[i13] = i12;
                                                    arrayListArr2[i10].remove(i12);
                                                    e02.M.l(jpdVar3.set.id);
                                                    e02.N.l(jpdVar3.set.id);
                                                    e02.R.remove(jpdVar3.set.short_name);
                                                } else {
                                                    i13++;
                                                    i8 = i7;
                                                    z5 = z4;
                                                }
                                            } else {
                                                i7 = i8;
                                                z4 = z5;
                                            }
                                        }
                                        i12++;
                                        i8 = i7;
                                        z5 = z4;
                                    }
                                    boolean z6 = i8;
                                    int i14 = z5;
                                    ArrayList arrayList7 = arrayListArr2[i10];
                                    int i15 = e02.c0[i10];
                                    long[] jArr = e02.b0;
                                    long t = ut6.t(arrayList7);
                                    jArr[i10] = t;
                                    int i16 = i10;
                                    e02.O1(i16, i15, t, arrayList7);
                                    jq7 notificationCenter = e02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                    objArr[i14] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                        e02.j1(((jpd) arrayList6.get(i17)).set.id, i14);
                                    }
                                    f1b f1bVar = new f1b(context, jpdVar2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r14 = new boolean[i14];
                                    u31 u31Var = new u31(null, context, z6);
                                    u31Var.b = new af6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                    u31Var.c = new kt2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                    f1bVar.setButton(u31Var);
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        e02.X.k(((jpd) arrayList6.get(i18)).set.id, new ht6(u31Var, (byte) 1));
                                    }
                                    w31.g(eVar, f1bVar, 2750).j();
                                }
                            } else {
                                int i19 = 0;
                                while (i19 < arrayList6.size()) {
                                    jpd jpdVar4 = (jpd) arrayList6.get(i19);
                                    Context context2 = wy3Var3.getContext();
                                    boolean z7 = i19 == 0;
                                    if (jpdVar4 != null) {
                                        ut6.e0(yhf.w0).k2(context2, jpdVar4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i19++;
                                }
                            }
                            wy3Var3.B0(false);
                            break;
                    }
                }
            });
            G0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(md6.G(((jpd) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(md6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: my3
            public final /* synthetic */ wy3 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v0, types: [boolean[], java.io.Serializable] */
            /* JADX WARN: Type inference failed for: r8v7, types: [int[], java.io.Serializable] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jpd jpdVar2;
                int i7;
                boolean z4;
                int i8 = 0;
                boolean z5 = true;
                switch (b) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        int i9 = 0;
                        while (true) {
                            int size3 = arrayList5.size();
                            wy3 wy3Var2 = this.b;
                            if (i9 >= size3) {
                                wy3Var2.B0(true);
                                if (size2 <= 1) {
                                    wy3Var2.dismiss();
                                    break;
                                }
                            } else {
                                wy3.A0(wy3Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new lo2(wy3Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                i9++;
                            }
                        }
                        break;
                    default:
                        wy3 wy3Var3 = this.b;
                        wy3Var3.dismiss();
                        e eVar = wy3Var3.l1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            ut6 e02 = ut6.e0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = e02.K;
                            if (!arrayList6.isEmpty() && (jpdVar2 = (jpd) b50.g(1, arrayList6)) != null) {
                                uzc uzcVar2 = jpdVar2.set;
                                int i10 = uzcVar2.masks ? 1 : uzcVar2.emojis ? 5 : 0;
                                for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                    ((jpd) arrayList6.get(i11)).set.archived = false;
                                }
                                ?? r8 = new int[arrayList6.size()];
                                int i12 = 0;
                                while (i12 < arrayListArr2[i10].size()) {
                                    jpd jpdVar3 = (jpd) arrayListArr2[i10].get(i12);
                                    int i13 = i8;
                                    while (true) {
                                        if (i13 < arrayList6.size()) {
                                            i7 = i8;
                                            z4 = z5;
                                            if (jpdVar3.set.id == ((jpd) arrayList6.get(i13)).set.id) {
                                                r8[i13] = i12;
                                                arrayListArr2[i10].remove(i12);
                                                e02.M.l(jpdVar3.set.id);
                                                e02.N.l(jpdVar3.set.id);
                                                e02.R.remove(jpdVar3.set.short_name);
                                            } else {
                                                i13++;
                                                i8 = i7;
                                                z5 = z4;
                                            }
                                        } else {
                                            i7 = i8;
                                            z4 = z5;
                                        }
                                    }
                                    i12++;
                                    i8 = i7;
                                    z5 = z4;
                                }
                                boolean z6 = i8;
                                int i14 = z5;
                                ArrayList arrayList7 = arrayListArr2[i10];
                                int i15 = e02.c0[i10];
                                long[] jArr = e02.b0;
                                long t = ut6.t(arrayList7);
                                jArr[i10] = t;
                                int i16 = i10;
                                e02.O1(i16, i15, t, arrayList7);
                                jq7 notificationCenter = e02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                objArr[i14] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                    e02.j1(((jpd) arrayList6.get(i17)).set.id, i14);
                                }
                                f1b f1bVar = new f1b(context, jpdVar2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r14 = new boolean[i14];
                                u31 u31Var = new u31(null, context, z6);
                                u31Var.b = new af6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                u31Var.c = new kt2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                f1bVar.setButton(u31Var);
                                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                    e02.X.k(((jpd) arrayList6.get(i18)).set.id, new ht6(u31Var, (byte) 1));
                                }
                                w31.g(eVar, f1bVar, 2750).j();
                            }
                        } else {
                            int i19 = 0;
                            while (i19 < arrayList6.size()) {
                                jpd jpdVar4 = (jpd) arrayList6.get(i19);
                                Context context2 = wy3Var3.getContext();
                                boolean z7 = i19 == 0;
                                if (jpdVar4 != null) {
                                    ut6.e0(yhf.w0).k2(context2, jpdVar4, null, 0, null, null, true, z7, null, true);
                                }
                                i19++;
                            }
                        }
                        wy3Var3.B0(false);
                        break;
                }
            }
        });
        G0(true);
    }

    public final void F0(boolean z) {
        boolean z2 = pm.B(eve.u0(eve.b5, this.K0)) > 0.721f;
        boolean z3 = pm.B(eve.s(eve.u0(eve.m8, this.K0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        pm.q3(this, z2);
    }

    public final void G0(boolean z) {
        boolean z2 = !this.I1 && z;
        float M = this.u1.getVisibility() == 0 ? pm.M(19.0f) : 0;
        boolean z3 = this.A1;
        mx mxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : pm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            view.animate().translationY(z ? -(pm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(q33Var).start();
            ViewPropertyAnimator animate = mxVar.animate();
            if (!z3 && !z) {
                f = pm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(q33Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : pm.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(pm.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = pm.M(68.0f) - M;
            }
            mxVar.setTranslationY(f);
        }
        this.I1 = z;
    }

    @Override // ny0
    public final int L() {
        mx mxVar = this.p1;
        int measuredHeight = (mxVar == null ? 0 : mxVar.getMeasuredHeight()) - z0();
        ViewGroup viewGroup = this.b;
        return pm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + pm.n;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sy3 sy3Var;
        jpd jpdVar;
        if (i != jq7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            mx mxVar = this.p1;
            if (i3 >= mxVar.getChildCount()) {
                E0();
                return;
            }
            View childAt = mxVar.getChildAt(i3);
            if ((childAt instanceof sy3) && (jpdVar = (sy3Var = (sy3) childAt).r) != null && jpdVar.set != null) {
                sy3Var.a(ut6.e0(this.a).E0(sy3Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public void dismiss() {
        py3 py3Var = this.o1;
        if (py3Var != null && py3Var.s) {
            py3Var.s = false;
            py3Var.invalidate();
        }
        super.dismiss();
        oy3 oy3Var = this.n1;
        if (oy3Var != null) {
            jq7.f(oy3Var.d).n(oy3Var, jq7.D0);
        }
        jq7.e().k(jq7.m1, 4);
    }

    @Override // ny0
    public final void m0() {
        Boolean bool;
        try {
            super.m0();
            qh2 qh2Var = this.y1;
            if (qh2Var != null) {
                qh2Var.b(eve.u0(eve.xi, this.K0));
            }
            py3 py3Var = this.o1;
            if (py3Var != null && (bool = py3Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.a).b(this, jq7.z0);
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        if (aw2.e().E) {
            aw2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.z0);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        uzc uzcVar;
        super.show();
        xc xcVar = new xc(this, (byte) 7);
        this.q1 = xcVar;
        this.p1.setAdapter(xcVar);
        byte b = 0;
        jq7.e().k(jq7.l1, 4);
        oy3 oy3Var = this.n1;
        if (!oy3Var.e) {
            oy3Var.e = true;
            wy3 wy3Var = oy3Var.f;
            int i = oy3Var.d;
            oy3Var.b = new ArrayList(oy3Var.a.size());
            oy3Var.c = new ArrayList[oy3Var.a.size()];
            jq7.f(i).b(oy3Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < oy3Var.c.length) {
                    jpd n0 = ut6.e0(i).n0((a5c) oy3Var.a.get(i2), null, false, false, new aw1(oy3Var, zArr, (byte) 18));
                    if (oy3Var.c.length != 1 || n0 == null || (uzcVar = n0.set) == null || uzcVar.emojis) {
                        oy3Var.b.add(n0);
                        oy3Var.a(i2, n0);
                        i2++;
                    } else {
                        pm.h3(new ty3(oy3Var, b));
                        Context context = wy3Var.getContext();
                        e eVar = wy3Var.l1;
                        a5c a5cVar = (a5c) oy3Var.a.get(i2);
                        e eVar2 = wy3Var.l1;
                        new i2b(context, eVar, a5cVar, null, eVar2 instanceof ku1 ? ((ku1) eVar2).e0 : null, wy3Var.K0).show();
                    }
                } else {
                    wy3 wy3Var2 = oy3Var.h;
                    wy3Var2.E0();
                    mx mxVar = wy3Var2.p1;
                    if (mxVar != null && mxVar.getAdapter() != null) {
                        mxVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.l1;
        ut6.e0(eVar3 == null ? yhf.w0 : eVar3.getCurrentAccount()).E(5);
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        mx mxVar = this.p1;
        if (mxVar == null || mxVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = mxVar.getChildAt(0);
        m62 m62Var = this.m1;
        return childAt != m62Var ? this.b.getPaddingTop() : m62Var.getBottom() + ((int) mxVar.getY());
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
