// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zs6 extends e implements oqa, vp4, uv7 {
    public boolean H;
    public boolean I;
    public int J;
    public a8 K;
    public a8 L;
    public a8 M;
    public fq6 N;
    public final g75[] O;
    public int P;
    public FrameLayout Q;
    public v61 R;
    public fo0 S;
    public View T;
    public eg7 U;
    public ys6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public nqa b;
    public vub c;
    public rzc d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public tta s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public zs6(Bundle bundle, nqa nqaVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new g75[2];
        this.P = -1;
        this.b = nqaVar;
    }

    @Override // vp4
    public final List J() {
        Activity parentActivity = getParentActivity();
        js3 js3Var = ela.m;
        return Arrays.asList(new up4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new vs6(this, (byte) 1)));
    }

    @Override // oqa
    public final void X() {
        nqa nqaVar;
        ys6 ys6Var = this.V;
        if (ys6Var != null && (nqaVar = this.b) != null) {
            ys6Var.setNewMediaCounts(nqaVar.c);
        }
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.V.B0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        di0 di0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 8));
        sx5 sx5Var = new sx5((byte) 7, context, this);
        this.fragmentView = sx5Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        di0 baseSimpleGlass = getBaseSimpleGlass();
        ys6 ys6Var = new ys6(this, context, this.e, this.b, this.c, this.d, this.W, this, new xs6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = ys6Var;
        ys6Var.setOnTopPanelShiftChanged(new vs6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        sx5Var.addView(this.V, nqh.c(-1.0f, -1));
        final byte b2 = 3;
        if (l0()) {
            tta a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ki6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, R.drawable.msg_zoomin, ki6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: ws6
                public final /* synthetic */ zs6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    int i2;
                    byte b3 = b;
                    oy0 oy0Var = oy0.H;
                    zs6 zs6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = zs6Var.H;
                            if (z && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i3 = -zs6Var.J;
                                zs6Var.J = i3;
                                nm.F3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = zs6Var.x;
                                boolean z2 = !z;
                                zs6Var.H = z2;
                                a8Var2.setChecked(z2);
                                ys6 ys6Var2 = zs6Var.V;
                                boolean z3 = zs6Var.H;
                                boolean z4 = zs6Var.I;
                                hpa hpaVar = ys6Var2.S;
                                if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                    wdbVar2.n = z3;
                                    wdbVar2.o = z4;
                                    wdbVar2.d(true);
                                }
                                hpa hpaVar2 = ys6Var2.T;
                                if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                    wdbVar.n = z3;
                                    wdbVar.o = z4;
                                    wdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = zs6Var.I;
                            if (z5 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = zs6Var.y;
                                boolean z6 = !z5;
                                zs6Var.I = z6;
                                a8Var4.setChecked(z6);
                                ys6 ys6Var3 = zs6Var.V;
                                boolean z7 = zs6Var.H;
                                boolean z8 = zs6Var.I;
                                hpa hpaVar3 = ys6Var3.S;
                                if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                    wdbVar4.n = z7;
                                    wdbVar4.o = z8;
                                    wdbVar4.d(true);
                                }
                                hpa hpaVar4 = ys6Var3.T;
                                if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                    wdbVar3.n = z7;
                                    wdbVar3.o = z8;
                                    wdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            boolean z9 = zs6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < zs6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z9) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7((Object) zs6Var2, (Object) arrayList, z9, (byte) 29);
                                ke5 ke5Var = new ke5((Object) zs6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? u41.b0(zs6Var2).L(R.raw.contact_check, ki6.G(i2, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j() : u41.b0(zs6Var2).J(R.raw.chats_archived, ki6.G(i2, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j()).w = new vm6(zs6Var2, zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e2 = this.s.e(9, R.drawable.msg_zoomout, ki6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: ws6
                public final /* synthetic */ zs6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    int i2;
                    byte b3 = r2;
                    oy0 oy0Var = oy0.H;
                    zs6 zs6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = zs6Var.H;
                            if (z && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i3 = -zs6Var.J;
                                zs6Var.J = i3;
                                nm.F3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = zs6Var.x;
                                boolean z2 = !z;
                                zs6Var.H = z2;
                                a8Var2.setChecked(z2);
                                ys6 ys6Var2 = zs6Var.V;
                                boolean z3 = zs6Var.H;
                                boolean z4 = zs6Var.I;
                                hpa hpaVar = ys6Var2.S;
                                if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                    wdbVar2.n = z3;
                                    wdbVar2.o = z4;
                                    wdbVar2.d(true);
                                }
                                hpa hpaVar2 = ys6Var2.T;
                                if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                    wdbVar.n = z3;
                                    wdbVar.o = z4;
                                    wdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = zs6Var.I;
                            if (z5 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = zs6Var.y;
                                boolean z6 = !z5;
                                zs6Var.I = z6;
                                a8Var4.setChecked(z6);
                                ys6 ys6Var3 = zs6Var.V;
                                boolean z7 = zs6Var.H;
                                boolean z8 = zs6Var.I;
                                hpa hpaVar3 = ys6Var3.S;
                                if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                    wdbVar4.n = z7;
                                    wdbVar4.o = z8;
                                    wdbVar4.d(true);
                                }
                                hpa hpaVar4 = ys6Var3.T;
                                if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                    wdbVar3.n = z7;
                                    wdbVar3.o = z8;
                                    wdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            boolean z9 = zs6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < zs6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z9) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7((Object) zs6Var2, (Object) arrayList, z9, (byte) 29);
                                ke5 ke5Var = new ke5((Object) zs6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? u41.b0(zs6Var2).L(R.raw.contact_check, ki6.G(i2, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j() : u41.b0(zs6Var2).J(R.raw.chats_archived, ki6.G(i2, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j()).w = new vm6(zs6Var2, zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e3 = this.s.e(10, R.drawable.msg_calendar2, ki6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            tta ttaVar = this.s;
            a8 d = ttaVar.d(6, 0, null, ki6.M0(2131748292, null), true, true, ttaVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: ws6
                public final /* synthetic */ zs6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    int i2;
                    byte b32 = b3;
                    oy0 oy0Var = oy0.H;
                    zs6 zs6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = zs6Var.H;
                            if (z && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i3 = -zs6Var.J;
                                zs6Var.J = i3;
                                nm.F3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = zs6Var.x;
                                boolean z2 = !z;
                                zs6Var.H = z2;
                                a8Var2.setChecked(z2);
                                ys6 ys6Var2 = zs6Var.V;
                                boolean z3 = zs6Var.H;
                                boolean z4 = zs6Var.I;
                                hpa hpaVar = ys6Var2.S;
                                if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                    wdbVar2.n = z3;
                                    wdbVar2.o = z4;
                                    wdbVar2.d(true);
                                }
                                hpa hpaVar2 = ys6Var2.T;
                                if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                    wdbVar.n = z3;
                                    wdbVar.o = z4;
                                    wdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = zs6Var.I;
                            if (z5 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = zs6Var.y;
                                boolean z6 = !z5;
                                zs6Var.I = z6;
                                a8Var4.setChecked(z6);
                                ys6 ys6Var3 = zs6Var.V;
                                boolean z7 = zs6Var.H;
                                boolean z8 = zs6Var.I;
                                hpa hpaVar3 = ys6Var3.S;
                                if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                    wdbVar4.n = z7;
                                    wdbVar4.o = z8;
                                    wdbVar4.d(true);
                                }
                                hpa hpaVar4 = ys6Var3.T;
                                if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                    wdbVar3.n = z7;
                                    wdbVar3.o = z8;
                                    wdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            boolean z9 = zs6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < zs6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z9) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7((Object) zs6Var2, (Object) arrayList, z9, (byte) 29);
                                ke5 ke5Var = new ke5((Object) zs6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? u41.b0(zs6Var2).L(R.raw.contact_check, ki6.G(i2, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j() : u41.b0(zs6Var2).J(R.raw.chats_archived, ki6.G(i2, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j()).w = new vm6(zs6Var2, zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            tta ttaVar2 = this.s;
            a8 d2 = ttaVar2.d(7, 0, null, ki6.M0(2131748291, null), true, true, ttaVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: ws6
                public final /* synthetic */ zs6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    int i2;
                    byte b32 = b2;
                    oy0 oy0Var = oy0.H;
                    zs6 zs6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = zs6Var.H;
                            if (z && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i3 = -zs6Var.J;
                                zs6Var.J = i3;
                                nm.F3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = zs6Var.x;
                                boolean z2 = !z;
                                zs6Var.H = z2;
                                a8Var2.setChecked(z2);
                                ys6 ys6Var2 = zs6Var.V;
                                boolean z3 = zs6Var.H;
                                boolean z4 = zs6Var.I;
                                hpa hpaVar = ys6Var2.S;
                                if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                    wdbVar2.n = z3;
                                    wdbVar2.o = z4;
                                    wdbVar2.d(true);
                                }
                                hpa hpaVar2 = ys6Var2.T;
                                if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                    wdbVar.n = z3;
                                    wdbVar.o = z4;
                                    wdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = zs6Var.I;
                            if (z5 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = zs6Var.y;
                                boolean z6 = !z5;
                                zs6Var.I = z6;
                                a8Var4.setChecked(z6);
                                ys6 ys6Var3 = zs6Var.V;
                                boolean z7 = zs6Var.H;
                                boolean z8 = zs6Var.I;
                                hpa hpaVar3 = ys6Var3.S;
                                if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                    wdbVar4.n = z7;
                                    wdbVar4.o = z8;
                                    wdbVar4.d(true);
                                }
                                hpa hpaVar4 = ys6Var3.T;
                                if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                    wdbVar3.n = z7;
                                    wdbVar3.o = z8;
                                    wdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            boolean z9 = zs6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < zs6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z9) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7((Object) zs6Var2, (Object) arrayList, z9, (byte) 29);
                                ke5 ke5Var = new ke5((Object) zs6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? u41.b0(zs6Var2).L(R.raw.contact_check, ki6.G(i2, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j() : u41.b0(zs6Var2).J(R.raw.chats_archived, ki6.G(i2, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j()).w = new vm6(zs6Var2, zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        g75[] g75VarArr = this.O;
        if (i2 == 1) {
            fq6 fq6Var = new fq6(context, getResourceProvider());
            this.N = fq6Var;
            fq6Var.setClipChildren(false);
            this.N.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
            g75VarArr[0] = g75.c(context, getResourceProvider(), f75.V, 2131746215);
            g75VarArr[1] = g75.c(context, getResourceProvider(), f75.W, 2131746191);
            for (int i3 = 0; i3 < g75VarArr.length; i3++) {
                g75VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(g75VarArr[i3]);
                this.N.j(g75VarArr[i3], true, false);
            }
            di0Var = baseSimpleGlass;
            in0 c = di0Var.c.c(this.N, ksg.g(getResourceProvider()), false);
            vs8.s(c, nm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            sx5Var.addView(this.N, nqh.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(nm.M(16.0f), nm.M(8.0f), nm.M(16.0f), nm.M(8.0f));
            v61 v61Var = new v61(getResourceProvider(), context, true);
            this.R = v61Var;
            v61Var.i(ki6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: ws6
                public final /* synthetic */ zs6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wdb wdbVar;
                    wdb wdbVar2;
                    wdb wdbVar3;
                    wdb wdbVar4;
                    int i22;
                    byte b32 = b4;
                    oy0 oy0Var = oy0.H;
                    zs6 zs6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = zs6Var.V.V1(null, null);
                            if (V1 != null) {
                                zs6Var.p0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = zs6Var.V.W1(null, null);
                            if (W1 != null) {
                                zs6Var.p0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = zs6Var.H;
                            if (z && !zs6Var.I) {
                                oy0Var.a();
                                a8 a8Var = zs6Var.x;
                                int i32 = -zs6Var.J;
                                zs6Var.J = i32;
                                nm.F3(i32, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = zs6Var.x;
                                boolean z2 = !z;
                                zs6Var.H = z2;
                                a8Var2.setChecked(z2);
                                ys6 ys6Var2 = zs6Var.V;
                                boolean z3 = zs6Var.H;
                                boolean z4 = zs6Var.I;
                                hpa hpaVar = ys6Var2.S;
                                if (hpaVar != null && (wdbVar2 = hpaVar.s) != null) {
                                    wdbVar2.n = z3;
                                    wdbVar2.o = z4;
                                    wdbVar2.d(true);
                                }
                                hpa hpaVar2 = ys6Var2.T;
                                if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null) {
                                    wdbVar.n = z3;
                                    wdbVar.o = z4;
                                    wdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = zs6Var.I;
                            if (z5 && !zs6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = zs6Var.y;
                                int i4 = -zs6Var.J;
                                zs6Var.J = i4;
                                nm.F3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = zs6Var.y;
                                boolean z6 = !z5;
                                zs6Var.I = z6;
                                a8Var4.setChecked(z6);
                                ys6 ys6Var3 = zs6Var.V;
                                boolean z7 = zs6Var.H;
                                boolean z8 = zs6Var.I;
                                hpa hpaVar3 = ys6Var3.S;
                                if (hpaVar3 != null && (wdbVar4 = hpaVar3.s) != null) {
                                    wdbVar4.n = z7;
                                    wdbVar4.o = z8;
                                    wdbVar4.d(true);
                                }
                                hpa hpaVar4 = ys6Var3.T;
                                if (hpaVar4 != null && (wdbVar3 = hpaVar4.s) != null) {
                                    wdbVar3.n = z7;
                                    wdbVar3.o = z8;
                                    wdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            zs6 zs6Var2 = this.b;
                            eg7 eg7Var = zs6Var2.U;
                            if (eg7Var != null) {
                                eg7Var.run();
                                zs6Var2.U = null;
                            }
                            n41.e();
                            boolean z9 = zs6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (zs6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < zs6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((xa7) zs6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            zs6Var2.V.E(false);
                            if (z9) {
                                zs6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                zs6Var2.getMessagesController().S1().q0(zs6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                zs6Var2.U = new eg7((Object) zs6Var2, (Object) arrayList, z9, (byte) 29);
                                ke5 ke5Var = new ke5((Object) zs6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? u41.b0(zs6Var2).L(R.raw.contact_check, ki6.G(i22, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743336, null), ke5Var).j() : u41.b0(zs6Var2).J(R.raw.chats_archived, ki6.G(i22, "StoryArchived", new Object[0]), ki6.M0(2131743336, null), 5000, false, ke5Var).j()).w = new vm6(zs6Var2, zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, nqh.c(56.0f, -1));
            this.Q.setVisibility(4);
            sx5Var.addView(this.Q, nqh.e(-1, 72, 80));
            this.S = new fo0(0, new vl6(this, b4), h63.h, 320L, false);
            setBulletinDelegate(new tz(this, (byte) 14));
        } else {
            di0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(di0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(di0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        fq6 fq6Var2 = this.N;
        sx5Var.addView(view4, fq6Var2 != null ? sx5Var.indexOfChild(fq6Var2) : sx5Var.getChildCount(), nqh.e(-1, 0, 80));
        di0Var.k(sx5Var, this.simpleActionBar, getResourceProvider());
        di0Var.p = new ci0(this, sx5Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        o0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ki6.H(' ', "FoundStories", i));
        }
        j0();
        n0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            fq6 fq6Var3 = this.N;
            if (fq6Var3 != null && this.P != r13) {
                this.P = r13;
                fq6Var3.r(g75VarArr[r13], false);
            }
        }
        return sx5Var;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            rzc rzcVar = (rzc) objArr[1];
            this.d = rzcVar;
            ys6 ys6Var = this.V;
            if (ys6Var != null) {
                ys6Var.setUserInfo(rzcVar);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        return (getLastStoryViewer() == null || !getLastStoryViewer().w()) ? navigationBarColor : getLastStoryViewer().e(navigationBarColor);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.V.getThemeDescriptions());
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.V.B0()) {
            return false;
        }
        ys6 ys6Var = this.V;
        return ys6Var.getSelectedTab() == ys6Var.z0.getFirstTabId();
    }

    public final void j0() {
        if (this.V == null) {
            return;
        }
        int i = 0;
        int M = this.N != null ? nm.M(72.0f) : 0;
        ys6 ys6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = uqa.i2;
        ys6Var.p1(di0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - nm.M(6.666f), di0.g(this.mSystemInsets.b), di0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + nm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.T.getLayoutParams().height != topPanelShift) {
                this.T.getLayoutParams().height = topPanelShift;
                this.T.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.mSystemInsets.d;
            layoutParams.height = i2 + M;
            View view2 = this.navigationBarFadeView;
            if (i2 < nm.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        k0();
    }

    public final void k0() {
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = nm.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        this.N.setVisibility(f < 1.0f ? 0 : 4);
        this.Q.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.Q.setAlpha(f);
        this.Q.setVisibility(f > 0.0f ? 0 : 4);
    }

    public final boolean l0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    public final void m0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void n0() {
        int i;
        ys6 ys6Var = this.V;
        if (ys6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = ys6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = ki6.a0;
            if (closestTab == 8 || closestTab == 9) {
                a8 a8Var = this.M;
                if (a8Var != null) {
                    a8Var.setEnabled(this.V.t());
                    a8 a8Var2 = this.M;
                    a8Var2.setAlpha(a8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                a8 a8Var3 = this.L;
                if (a8Var3 != null) {
                    a8Var3.setEnabled(this.V.s());
                    a8 a8Var4 = this.L;
                    a8Var4.setAlpha(a8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int Y = this.V.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        m0(ki6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    m0(Y > 0 ? ki6.G(Y, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    m0(Y > 0 ? ki6.G(Y, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                o0(true);
                tta ttaVar = this.s;
                if (ttaVar != null) {
                    ttaVar.Y(Y > 0, true);
                }
                v61 v61Var = this.R;
                if (v61Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        v61Var.i(ki6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        v61Var.i(ki6.M0(2131745471, null), z2, true);
                    }
                    this.Y = closestTab;
                }
                a8 a8Var5 = this.K;
                if (a8Var5 != null) {
                    boolean z3 = Y > 0;
                    a8Var5.setEnabled(z3);
                    this.K.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                m0(ki6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            m0(ki6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            m0(ki6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            m0(ki6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        m0(ki6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        m0(ki6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        m0(ki6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        m0(ki6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        m0(ki6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        m0(ki6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        ii7 N0 = gj7.w1(this.currentAccount).N0(this.e);
                        m0(ki6.G(N0 == null ? 0 : N0.b.size() + N0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void o0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = ki6.M0(2131746198, null);
            } else if (i == 1) {
                ys6 ys6Var = this.V;
                if (ys6Var != null && ys6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = ki6.M0(z2 ? 2131746198 : 2131746219, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = ki6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ki6.M0(2131747937, null);
                } else if (fj3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    qzc b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : null;
                    if (b2 != null) {
                        str = hx2.m(0, b2.first_name, b2.last_name);
                    }
                    str = null;
                } else if (fj3.D(j)) {
                    qzc b22 = getMessagesController().b2(Long.valueOf(j));
                    if (b22 != null) {
                        str = b22.self ? ki6.M0(2131745463, null) : hx2.m(0, b22.first_name, b22.last_name);
                    }
                    str = null;
                } else {
                    tub O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = ki6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        mta mtaVar = this.simpleActionBar;
        if (!z) {
            mtaVar.setTitle(str2);
            return;
        }
        mtaVar.getClass();
        h63 h63Var = h63.h;
        if (mtaVar.O()) {
            mtaVar.c.f(str2, z3, 320L, h63Var);
        } else {
            mtaVar.setTitle(str2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            ys6 ys6Var = this.V;
            if (!ys6Var.r1) {
                return super.onBackPressed(z);
            }
            if (z) {
                ys6Var.E(false);
            }
        } else if (z) {
            closeSheet();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, 0);
        this.e = getArguments().getLong("dialog_id");
        this.f = getArguments().getLong("topic_id", 0L);
        this.h = getArguments().getString("hashtag", "");
        this.n = getArguments().getString("username", "");
        this.r = getArguments().getInt("storiesCount", -1);
        int i = this.a;
        this.W = getArguments().getInt("start_from", i == 2 ? 9 : i == 1 ? 8 : 0);
        getNotificationCenter().b(this, yv7.G0);
        getNotificationCenter().b(this, yv7.o5);
        getNotificationCenter().b(this, yv7.c3);
        if (fj3.D(this.e) && this.f == 0) {
            qzc b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (n6f.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        nqa nqaVar = this.b;
        if (nqaVar == null) {
            nqaVar = new nqa(this);
            this.b = nqaVar;
        }
        nqaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.G0);
        getNotificationCenter().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.c3);
        eg7 eg7Var = this.U;
        if (eg7Var != null) {
            this.U = null;
            nm.h3(eg7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        j0();
    }

    public final void p0(boolean z, boolean z2) {
        this.M.setEnabled(z);
        this.M.animate().alpha(z ? 1.0f : 0.5f).start();
        this.L.setEnabled(z2);
        this.L.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
