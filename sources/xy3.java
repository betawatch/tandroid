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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class xy3 extends nx0 implements hq7 {
    public static Pattern P1;
    public m8 A1;
    public final boolean B1;
    public boolean C1;
    public float D1;
    public int E1;
    public int F1;
    public final mm G1;
    public final iy3 H1;
    public int I1;
    public boolean J1;
    public long K1;
    public ValueAnimator L1;
    public boolean M1;
    public PorterDuffColorFilter N1;
    public int O1;
    public LongSparseArray l1;
    public final e m1;
    public final a72 n1;
    public final jy3 o1;
    public final py3 p1;
    public final hw q1;
    public ny3 r1;
    public final View s1;
    public final FrameLayout t1;
    public final TextView u1;
    public final TextView v1;
    public final zn8 w1;
    public final u75 x1;
    public final my6 y1;
    public final mi2 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xy3(e eVar, Context context, trb trbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        trb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? trbVar : eVar.getResourceProvider();
        this.E1 = -1;
        this.F1 = -1;
        this.H1 = new iy3(this);
        this.I1 = -1;
        this.J1 = false;
        this.M1 = true;
        this.m1 = eVar;
        J();
        if (arrayList != null) {
            this.B1 = arrayList.size() > 1;
        }
        this.o1 = new jy3(this, this.a, arrayList);
        float M = hl.M(32.0f);
        float M2 = hl.M(3.5f);
        int i = xrb.Fi;
        this.z1 = new mi2(M, M2, xrb.v0(i, this.J0));
        py3 py3Var = new py3(this, context);
        this.p1 = py3Var;
        this.b = py3Var;
        byte b = 8;
        this.n1 = new a72(context, b);
        hw hwVar = new hw(this, context, this.J0);
        this.q1 = hwVar;
        this.G1 = new mm(0.0f, hwVar, 0L, 1250L, v43.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, hl.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        hwVar.setWillNotDraw(false);
        hwVar.setSelectorRadius(hl.M(6.0f));
        vsb.l(hwVar, 20, xrb.i6, resourceProvider);
        hwVar.setPadding(hl.M(8.0f), 0, hl.M(8.0f), hl.M(this.B1 ? 8.0f : 68.0f));
        u75 u75Var = new u75(8);
        this.x1 = u75Var;
        hwVar.setLayoutManager(u75Var);
        byte b2 = 4;
        hwVar.i(new kr(this, b2));
        hwVar.j(new dp2(this, b));
        o62 o62Var = new o62(this, arrayList, eVar, resourceProvider);
        hwVar.setOnItemClickListener(o62Var);
        hwVar.setOnItemLongClickListener(new x72((Object) this, (Object) context, (byte) 29));
        hwVar.setOnTouchListener(new f8(this, o62Var, b2));
        u75Var.j1(false);
        u75Var.O = new ly3(this);
        this.y1 = new my6(hwVar, u75Var);
        this.b.addView(hwVar, rwe.e(-1, -1, 51));
        View view = new View(context);
        this.s1 = view;
        vsb.h(xrb.V5, null, view);
        this.b.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 80));
        view.setTranslationY(-hl.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.t1 = frameLayout;
        vsb.h(xrb.h5, this.J0, frameLayout);
        this.b.addView(frameLayout, rwe.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.u1 = textView;
        textView.setVisibility(8);
        hf0 e = prb.e(xrb.v0(i, this.J0), 24.0f);
        rsb M3 = vsb.M(i);
        rsb e2 = vsb.e(i);
        trb trbVar2 = this.J0;
        textView.setBackground(e);
        vsb.j(textView, e, M3, e2, trbVar2);
        vsb.X(textView, xrb.Ji, this.J0);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        c3f.b(textView, 0.02f, 1.2f);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.v1 = l;
        l.setVisibility(8);
        int i3 = xrb.q7;
        hf0 Y = xrb.Y(xrb.v0(i3, this.J0) & 268435455, 0, 0);
        rsb g = vsb.g(i3, 15);
        trb trbVar3 = this.J0;
        l.setBackground(Y);
        vsb.j(l, Y, null, g, trbVar3);
        vsb.X(l, i3, this.J0);
        l.setTypeface(hl.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, rwe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        zn8 zn8Var = new zn8(this.J0, context, false);
        this.w1 = zn8Var;
        zn8Var.b(xd6.M0(2131743512, null), new yh3(this, (byte) 5), false);
        zn8Var.setIcon(R.raw.unlock_icon);
        zn8Var.w.setClickable(true);
        frameLayout.addView(zn8Var, rwe.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void F0(final e eVar, TLObject tLObject, final boolean z, final jp2 jp2Var, final xw3 xw3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = wec.t0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tLObject instanceof TLRPC.TL_messages_stickerSet ? (TLRPC.TL_messages_stickerSet) tLObject : null;
            if (tL_messages_stickerSet != null) {
                stickerSet = tL_messages_stickerSet.set;
            } else if (tLObject instanceof TLRPC.StickerSet) {
                stickerSet = (TLRPC.StickerSet) tLObject;
            }
            final TLRPC.StickerSet stickerSet2 = stickerSet;
            if (stickerSet2 != null) {
                Runnable runnable = (Runnable) qu6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (jp2Var != null) {
                        jp2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: gy3
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final jp2 jp2Var2 = jp2Var;
                        final xw3 xw3Var2 = xw3Var;
                        hl.d3(new Runnable() { // from class: ey3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                jp2 jp2Var3 = jp2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            w21.g(eVar3, new h7b(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            qu6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (jp2Var3 != null) {
                                            jp2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), xd6.M0(2131751062, null), 0).show();
                                        if (jp2Var3 != null) {
                                            jp2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (jp2Var3 != null) {
                                        jp2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                qu6.d0(i4).d1(i3, false, true, false, new lk3(xw3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final int E0() {
        if (this.b == null) {
            return 0;
        }
        hw hwVar = this.q1;
        if (hwVar == null || hwVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = hwVar.getChildAt(0);
        a72 a72Var = this.n1;
        return childAt != a72Var ? this.b.getPaddingTop() : a72Var.getBottom() + ((int) hwVar.getY());
    }

    public final void I0() {
        e eVar = this.m1;
        if (eVar != null) {
            new io8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void J0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.t1 == null) {
            return;
        }
        jy3 jy3Var = this.o1;
        ArrayList arrayList = jy3Var.b == null ? new ArrayList() : new ArrayList(jy3Var.b);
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
        qu6 d0 = qu6.d0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (d0.D0(stickerSet.id, true)) {
                    arrayList2.add(tL_messages_stickerSet);
                } else {
                    arrayList3.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        boolean z = jy3Var.a != null && arrayList.size() == jy3Var.a.size();
        if (!this.M1 && z && this.L1 == null) {
            this.L1 = ValueAnimator.ofFloat(this.D1, 1.0f);
            this.b.getY();
            this.L1.addUpdateListener(new dz1(this, (byte) 19));
            this.L1.setDuration(250L);
            this.L1.setInterpolator(v43.h);
            this.L1.start();
        }
        this.M1 = z;
        hw hwVar = this.q1;
        if (!z) {
            hwVar.setAlpha(0.0f);
        } else if (this.I1 >= 0) {
            int K0 = this.x1.K0();
            int E = this.r1.E(this.I1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                my6 my6Var = this.y1;
                my6Var.b = i3;
                my6Var.k(E, (hl.q.y / 2) - hl.M(170.0f), false, false);
            } else {
                hwVar.B0(E);
            }
            this.E1 = this.r1.E(this.I1);
            ny3 ny3Var = this.r1;
            int i4 = this.I1;
            xy3 xy3Var = ny3Var.c;
            boolean z2 = xy3Var.C1;
            jy3 jy3Var2 = xy3Var.o1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = jy3Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (jy3Var2.c.length > 1) {
                    size = Math.min(xy3Var.x1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.F1 = i5;
            this.G1.e(true, 1.0f);
            hwVar.invalidate();
            this.I1 = -1;
        }
        boolean z3 = this.M1;
        zn8 zn8Var = this.w1;
        TextView textView = this.u1;
        TextView textView2 = this.v1;
        if (!z3 || this.B1) {
            zn8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            L0(false);
            return;
        }
        zn8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(xd6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(xd6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: fy3
                public final /* synthetic */ xy3 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v3, types: [boolean[], java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r7v8, types: [int[], java.io.Serializable] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                    int i7;
                    boolean z4;
                    byte b3 = b2;
                    xy3 xy3Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                xy3.F0(xy3Var2.m1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new jp2(xy3Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            xy3Var2.G0(true);
                            if (size2 <= 1) {
                                xy3Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            xy3Var2.dismiss();
                            e eVar = xy3Var2.m1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                qu6 d02 = qu6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b00.g(1, arrayList6)) != null) {
                                    TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                    int i9 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                    for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                        ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                    }
                                    ?? r7 = new int[arrayList6.size()];
                                    int i11 = 0;
                                    while (i11 < arrayListArr2[i9].size()) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i9].get(i11);
                                        int i12 = i8;
                                        while (true) {
                                            if (i12 < arrayList6.size()) {
                                                i7 = i8;
                                                z4 = z5;
                                                if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                    r7[i12] = i11;
                                                    arrayListArr2[i9].remove(i11);
                                                    d02.J.l(tL_messages_stickerSet3.set.id);
                                                    d02.K.l(tL_messages_stickerSet3.set.id);
                                                    d02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                } else {
                                                    i12++;
                                                    i8 = i7;
                                                    z5 = z4;
                                                }
                                            } else {
                                                i7 = i8;
                                                z4 = z5;
                                            }
                                        }
                                        i11++;
                                        i8 = i7;
                                        z5 = z4;
                                    }
                                    boolean z6 = i8;
                                    int i13 = z5;
                                    ArrayList arrayList7 = arrayListArr2[i9];
                                    int i14 = d02.Z[i9];
                                    long[] jArr = d02.Y;
                                    int i15 = i9;
                                    long s = qu6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    lq7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(61, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    h7b h7bVar = new h7b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    u21 u21Var = new u21(null, context, z6);
                                    u21Var.b = new of6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    u21Var.c = new fu2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    h7bVar.setButton(u21Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new hb6(u21Var, (byte) 17));
                                    }
                                    w21.g(eVar, h7bVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = xy3Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        qu6.d0(wec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            xy3Var2.G0(false);
                            break;
                    }
                }
            });
            L0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            L0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(xd6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(xd6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: fy3
            public final /* synthetic */ xy3 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v3, types: [boolean[], java.io.Serializable] */
            /* JADX WARN: Type inference failed for: r7v8, types: [int[], java.io.Serializable] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                int i7;
                boolean z4;
                byte b3 = b;
                xy3 xy3Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            xy3.F0(xy3Var2.m1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new jp2(xy3Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        xy3Var2.G0(true);
                        if (size2 <= 1) {
                            xy3Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        xy3Var2.dismiss();
                        e eVar = xy3Var2.m1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            qu6 d02 = qu6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b00.g(1, arrayList6)) != null) {
                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                int i9 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                    ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                }
                                ?? r7 = new int[arrayList6.size()];
                                int i11 = 0;
                                while (i11 < arrayListArr2[i9].size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i9].get(i11);
                                    int i12 = i8;
                                    while (true) {
                                        if (i12 < arrayList6.size()) {
                                            i7 = i8;
                                            z4 = z5;
                                            if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                r7[i12] = i11;
                                                arrayListArr2[i9].remove(i11);
                                                d02.J.l(tL_messages_stickerSet3.set.id);
                                                d02.K.l(tL_messages_stickerSet3.set.id);
                                                d02.O.remove(tL_messages_stickerSet3.set.short_name);
                                            } else {
                                                i12++;
                                                i8 = i7;
                                                z5 = z4;
                                            }
                                        } else {
                                            i7 = i8;
                                            z4 = z5;
                                        }
                                    }
                                    i11++;
                                    i8 = i7;
                                    z5 = z4;
                                }
                                boolean z6 = i8;
                                int i13 = z5;
                                ArrayList arrayList7 = arrayListArr2[i9];
                                int i14 = d02.Z[i9];
                                long[] jArr = d02.Y;
                                int i15 = i9;
                                long s = qu6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                lq7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(61, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                h7b h7bVar = new h7b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                u21 u21Var = new u21(null, context, z6);
                                u21Var.b = new of6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                u21Var.c = new fu2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                h7bVar.setButton(u21Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new hb6(u21Var, (byte) 17));
                                }
                                w21.g(eVar, h7bVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = xy3Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    qu6.d0(wec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        xy3Var2.G0(false);
                        break;
                }
            }
        });
        L0(true);
    }

    public final void K0(boolean z) {
        boolean z2 = hl.B(xrb.v0(xrb.h5, this.J0)) > 0.721f;
        boolean z3 = hl.B(xrb.v(xrb.v0(xrb.s8, this.J0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        hl.m3(this, z2);
    }

    public final void L0(boolean z) {
        boolean z2 = !this.J1 && z;
        float M = this.v1.getVisibility() == 0 ? hl.M(19.0f) : 0;
        boolean z3 = this.B1;
        hw hwVar = this.q1;
        FrameLayout frameLayout = this.t1;
        View view = this.s1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : hl.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).start();
            view.animate().translationY(z ? -(hl.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(v43Var).start();
            ViewPropertyAnimator animate = hwVar.animate();
            if (!z3 && !z) {
                f = hl.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(v43Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : hl.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(hl.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = hl.M(68.0f) - M;
            }
            hwVar.setTranslationY(f);
        }
        this.J1 = z;
    }

    @Override // nx0
    public final int P() {
        hw hwVar = this.q1;
        int measuredHeight = (hwVar == null ? 0 : hwVar.getMeasuredHeight()) - E0();
        ViewGroup viewGroup = this.b;
        return hl.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + hl.n;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ty3 ty3Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != lq7.x0) {
            return;
        }
        int i3 = 0;
        while (true) {
            hw hwVar = this.q1;
            if (i3 >= hwVar.getChildCount()) {
                J0();
                return;
            }
            View childAt = hwVar.getChildAt(i3);
            if ((childAt instanceof ty3) && (tL_messages_stickerSet = (ty3Var = (ty3) childAt).r) != null && tL_messages_stickerSet.set != null) {
                ty3Var.a(qu6.d0(this.a).D0(ty3Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public void dismiss() {
        py3 py3Var = this.p1;
        if (py3Var != null && py3Var.x) {
            py3Var.x = false;
            py3Var.invalidate();
        }
        super.dismiss();
        jy3 jy3Var = this.o1;
        if (jy3Var != null) {
            lq7.f(jy3Var.d).n(jy3Var, lq7.B0);
        }
        lq7.e().k(lq7.k1, 4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.x0);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        if (cx2.e().E) {
            cx2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.x0);
    }

    @Override // nx0
    public final void q0() {
        Boolean bool;
        try {
            super.q0();
            mi2 mi2Var = this.z1;
            if (mi2Var != null) {
                mi2Var.b(xrb.v0(xrb.Fi, this.J0));
            }
            py3 py3Var = this.p1;
            if (py3Var != null && (bool = py3Var.c) != null) {
                K0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        ny3 ny3Var = new ny3(this);
        this.r1 = ny3Var;
        this.q1.setAdapter(ny3Var);
        byte b = 0;
        lq7.e().k(lq7.j1, 4);
        jy3 jy3Var = this.o1;
        if (!jy3Var.e) {
            jy3Var.e = true;
            xy3 xy3Var = jy3Var.f;
            int i = jy3Var.d;
            jy3Var.b = new ArrayList(jy3Var.a.size());
            jy3Var.c = new ArrayList[jy3Var.a.size()];
            lq7.f(i).b(jy3Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < jy3Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = qu6.d0(i).m0((TLRPC.InputStickerSet) jy3Var.a.get(i2), null, false, false, new ux1((Object) jy3Var, (Object) zArr, (byte) 16));
                    if (jy3Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        jy3Var.b.add(m0);
                        jy3Var.a(i2, m0);
                        i2++;
                    } else {
                        hl.d3(new uy3(jy3Var, b));
                        Context context = xy3Var.getContext();
                        e eVar = xy3Var.m1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) jy3Var.a.get(i2);
                        e eVar2 = xy3Var.m1;
                        new p8b(context, eVar, inputStickerSet, null, eVar2 instanceof cv1 ? ((cv1) eVar2).a0 : null, xy3Var.J0).show();
                    }
                } else {
                    xy3 xy3Var2 = jy3Var.h;
                    xy3Var2.J0();
                    hw hwVar = xy3Var2.q1;
                    if (hwVar != null && hwVar.getAdapter() != null) {
                        hwVar.getAdapter().f();
                    }
                }
            }
        }
        J0();
        e eVar3 = this.m1;
        qu6.d0(eVar3 == null ? wec.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public void G0(boolean z) {
    }

    public void H0() {
    }
}
