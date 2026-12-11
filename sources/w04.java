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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class w04 extends vy0 implements nu7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final fn C1;
    public final h04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final n82 j1;
    public final i04 k1;
    public final o04 l1;
    public final dx m1;
    public m04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final fs8 s1;
    public final gb5 t1;
    public final n17 u1;
    public final bk2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w04(e eVar, Context context, ewb ewbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        ewb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? ewbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new h04(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        F();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new i04(this, this.a, arrayList);
        float M = am.M(32.0f);
        float M2 = am.M(3.5f);
        int i = jwb.Di;
        this.v1 = new bk2(M, M2, jwb.w0(i, this.H0));
        o04 o04Var = new o04(this, context);
        this.l1 = o04Var;
        this.b = o04Var;
        this.j1 = new n82(context, (byte) 8);
        dx dxVar = new dx(this, context, this.H0);
        this.m1 = dxVar;
        this.C1 = new fn(0.0f, dxVar, 0L, 1250L, r63.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, am.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        dxVar.setWillNotDraw(false);
        dxVar.setSelectorRadius(am.M(6.0f));
        hxb.l(dxVar, 20, jwb.i6, resourceProvider);
        dxVar.setPadding(am.M(8.0f), 0, am.M(8.0f), am.M(this.x1 ? 8.0f : 68.0f));
        gb5 gb5Var = new gb5(8);
        this.t1 = gb5Var;
        dxVar.setLayoutManager(gb5Var);
        byte b = 4;
        dxVar.i(new js(this, b));
        dxVar.j(new pq2(this, (byte) 9));
        b82 b82Var = new b82(this, arrayList, eVar, resourceProvider);
        dxVar.setOnItemClickListener(b82Var);
        dxVar.setOnItemLongClickListener(new l92((Object) this, (Object) context, (byte) 29));
        dxVar.setOnTouchListener(new h8(this, b82Var, b));
        gb5Var.j1(false);
        gb5Var.O = new k04(this);
        this.u1 = new n17(dxVar, gb5Var);
        this.b.addView(dxVar, b1f.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        hxb.h(jwb.V5, null, view);
        this.b.addView(view, b1f.a(-1.0f, 1.0f / am.p, 80));
        view.setTranslationY(-am.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        hxb.h(jwb.h5, this.H0, frameLayout);
        this.b.addView(frameLayout, b1f.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        pg0 e = awb.e(jwb.w0(i, this.H0), 24.0f);
        dxb M3 = hxb.M(i);
        dxb e2 = hxb.e(i);
        ewb ewbVar2 = this.H0;
        textView.setBackground(e);
        hxb.j(textView, e, M3, e2, ewbVar2);
        hxb.X(textView, jwb.Hi, this.H0);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        n7f.b(textView, 0.02f, 1.2f);
        TextView l = zr8.l(frameLayout, textView, b1f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = jwb.q7;
        pg0 Y = jwb.Y(jwb.w0(i3, this.H0) & 268435455, 0, 0);
        dxb g = hxb.g(i3, 15);
        ewb ewbVar3 = this.H0;
        l.setBackground(Y);
        hxb.j(l, Y, null, g, ewbVar3);
        hxb.X(l, i3, this.H0);
        l.setTypeface(am.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, b1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        fs8 fs8Var = new fs8(this.H0, context, false);
        this.s1 = fs8Var;
        fs8Var.b(jh6.M0(2131743439, null), new jh3(this, (byte) 6), false);
        fs8Var.setIcon(R.raw.unlock_icon);
        fs8Var.w.setClickable(true);
        frameLayout.addView(fs8Var, b1f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final yq2 yq2Var, final fy3 fy3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = djc.t0;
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
                Runnable runnable = (Runnable) rx6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (yq2Var != null) {
                        yq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: f04
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final yq2 yq2Var2 = yq2Var;
                        final fy3 fy3Var2 = fy3Var;
                        am.f3(new Runnable() { // from class: d04
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                yq2 yq2Var3 = yq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            e41.g(eVar3, new tbb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            rx6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (yq2Var3 != null) {
                                            yq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), jh6.M0(2131751064, null), 0).show();
                                        if (yq2Var3 != null) {
                                            yq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (yq2Var3 != null) {
                                        yq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                rx6.d0(i4).d1(i3, false, true, false, new fm3(fy3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new os8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        i04 i04Var = this.k1;
        ArrayList arrayList = i04Var.b == null ? new ArrayList() : new ArrayList(i04Var.b);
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
        rx6 d0 = rx6.d0(this.a);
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
        boolean z = i04Var.a != null && arrayList.size() == i04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new h02(this, (byte) 21));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(r63.h);
            this.H1.start();
        }
        this.I1 = z;
        dx dxVar = this.m1;
        if (!z) {
            dxVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                n17 n17Var = this.u1;
                n17Var.b = i3;
                n17Var.d(E, (am.q.y / 2) - am.M(170.0f), false, false);
            } else {
                dxVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            m04 m04Var = this.n1;
            int i4 = this.E1;
            w04 w04Var = m04Var.c;
            boolean z2 = w04Var.y1;
            i04 i04Var2 = w04Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = i04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (i04Var2.c.length > 1) {
                    size = Math.min(w04Var.t1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.B1 = i5;
            this.C1.e(true, 1.0f);
            dxVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        fs8 fs8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            fs8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        fs8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(jh6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(jh6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: e04
                public final /* synthetic */ w04 b;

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
                    w04 w04Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                w04.z0(w04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new yq2(w04Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            w04Var2.A0(true);
                            if (size2 <= 1) {
                                w04Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            w04Var2.dismiss();
                            e eVar = w04Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                rx6 d02 = rx6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) j10.g(1, arrayList6)) != null) {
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
                                    long s = rx6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    ru7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    tbb tbbVar = new tbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    c41 c41Var = new c41(null, context, z6);
                                    c41Var.b = new aj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    c41Var.c = new aw2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    tbbVar.setButton(c41Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new s76(c41Var, (byte) 22));
                                    }
                                    e41.g(eVar, tbbVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = w04Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        rx6.d0(djc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            w04Var2.A0(false);
                            break;
                    }
                }
            });
            F0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(jh6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(jh6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: e04
            public final /* synthetic */ w04 b;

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
                w04 w04Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            w04.z0(w04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new yq2(w04Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        w04Var2.A0(true);
                        if (size2 <= 1) {
                            w04Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        w04Var2.dismiss();
                        e eVar = w04Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            rx6 d02 = rx6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) j10.g(1, arrayList6)) != null) {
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
                                long s = rx6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                ru7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                tbb tbbVar = new tbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                c41 c41Var = new c41(null, context, z6);
                                c41Var.b = new aj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                c41Var.c = new aw2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                tbbVar.setButton(c41Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new s76(c41Var, (byte) 22));
                                }
                                e41.g(eVar, tbbVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = w04Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    rx6.d0(djc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        w04Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = am.B(jwb.w0(jwb.h5, this.H0)) > 0.721f;
        boolean z3 = am.B(jwb.v(jwb.w0(jwb.s8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        am.o3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? am.M(19.0f) : 0;
        boolean z3 = this.x1;
        dx dxVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : am.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            view.animate().translationY(z ? -(am.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(r63Var).start();
            ViewPropertyAnimator animate = dxVar.animate();
            if (!z3 && !z) {
                f = am.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(r63Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : am.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(am.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = am.M(68.0f) - M;
            }
            dxVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // vy0
    public final int L() {
        dx dxVar = this.m1;
        int measuredHeight = (dxVar == null ? 0 : dxVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return am.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + am.n;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s04 s04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != ru7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            dx dxVar = this.m1;
            if (i3 >= dxVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = dxVar.getChildAt(i3);
            if ((childAt instanceof s04) && (tL_messages_stickerSet = (s04Var = (s04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                s04Var.a(rx6.d0(this.a).D0(s04Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public void dismiss() {
        o04 o04Var = this.l1;
        if (o04Var != null && o04Var.x) {
            o04Var.x = false;
            o04Var.invalidate();
        }
        super.dismiss();
        i04 i04Var = this.k1;
        if (i04Var != null) {
            ru7.f(i04Var.d).n(i04Var, ru7.D0);
        }
        ru7.e().k(ru7.m1, 4);
    }

    @Override // vy0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            bk2 bk2Var = this.v1;
            if (bk2Var != null) {
                bk2Var.b(jwb.w0(jwb.Di, this.H0));
            }
            o04 o04Var = this.l1;
            if (o04Var != null && (bool = o04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.z0);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (vy2.e().E) {
            vy2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.z0);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        m04 m04Var = new m04(this);
        this.n1 = m04Var;
        this.m1.setAdapter(m04Var);
        byte b = 0;
        ru7.e().k(ru7.l1, 4);
        i04 i04Var = this.k1;
        if (!i04Var.e) {
            i04Var.e = true;
            w04 w04Var = i04Var.f;
            int i = i04Var.d;
            i04Var.b = new ArrayList(i04Var.a.size());
            i04Var.c = new ArrayList[i04Var.a.size()];
            ru7.f(i).b(i04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < i04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = rx6.d0(i).m0((TLRPC.InputStickerSet) i04Var.a.get(i2), null, false, false, new tx1((Object) i04Var, (Object) zArr, (byte) 17));
                    if (i04Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        i04Var.b.add(m0);
                        i04Var.a(i2, m0);
                        i2++;
                    } else {
                        am.f3(new t04(i04Var, b));
                        Context context = w04Var.getContext();
                        e eVar = w04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) i04Var.a.get(i2);
                        e eVar2 = w04Var.i1;
                        new adb(context, eVar, inputStickerSet, null, eVar2 instanceof hw1 ? ((hw1) eVar2).a0 : null, w04Var.H0).show();
                    }
                } else {
                    w04 w04Var2 = i04Var.h;
                    w04Var2.D0();
                    dx dxVar = w04Var2.m1;
                    if (dxVar != null && dxVar.getAdapter() != null) {
                        dxVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        rx6.d0(eVar3 == null ? djc.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        dx dxVar = this.m1;
        if (dxVar == null || dxVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = dxVar.getChildAt(0);
        n82 n82Var = this.j1;
        return childAt != n82Var ? this.b.getPaddingTop() : n82Var.getBottom() + ((int) dxVar.getY());
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
