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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xz6 extends e implements l1b, tt4, a38 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public nw6 N;
    public final ib5[] O;
    public int P;
    public FrameLayout Q;
    public z71 R;
    public bp0 S;
    public View T;
    public pn7 U;
    public wz6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public k1b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public u4b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public xz6(Bundle bundle, k1b k1bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new ib5[2];
        this.P = -1;
        this.b = k1bVar;
    }

    @Override // tt4
    public final List H() {
        Activity parentActivity = getParentActivity();
        kv3 kv3Var = ova.m;
        return Arrays.asList(new st4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new tz6(this, (byte) 1)));
    }

    @Override // l1b
    public final void W() {
        k1b k1bVar;
        wz6 wz6Var = this.V;
        if (wz6Var != null && (k1bVar = this.b) != null) {
            wz6Var.setNewMediaCounts(k1bVar.c);
        }
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.V.A0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        wi0 wi0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 8));
        af6 af6Var = new af6((byte) 4, context, this);
        this.fragmentView = af6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        wz6 wz6Var = new wz6(this, context, this.e, this.b, this.c, this.d, this.W, this, new vz6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = wz6Var;
        wz6Var.setOnTopPanelShiftChanged(new tz6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        af6Var.addView(this.V, tzg.c(-1.0f, -1));
        final byte b2 = 3;
        if (l0()) {
            u4b a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(qo6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, qo6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: uz6
                public final /* synthetic */ xz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    int i2;
                    byte b3 = b;
                    oz0 oz0Var = oz0.H;
                    xz6 xz6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = xz6Var.H;
                            if (z && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i3 = -xz6Var.J;
                                xz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = xz6Var.x;
                                boolean z2 = !z;
                                xz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                wz6 wz6Var2 = xz6Var.V;
                                boolean z3 = xz6Var.H;
                                boolean z4 = xz6Var.I;
                                c0b c0bVar = wz6Var2.S;
                                if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                    fpbVar2.n = z3;
                                    fpbVar2.o = z4;
                                    fpbVar2.d(true);
                                }
                                e0b e0bVar = wz6Var2.T;
                                if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                    fpbVar.n = z3;
                                    fpbVar.o = z4;
                                    fpbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = xz6Var.I;
                            if (z5 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = xz6Var.y;
                                boolean z6 = !z5;
                                xz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                wz6 wz6Var3 = xz6Var.V;
                                boolean z7 = xz6Var.H;
                                boolean z8 = xz6Var.I;
                                c0b c0bVar2 = wz6Var3.S;
                                if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                    fpbVar4.n = z7;
                                    fpbVar4.o = z8;
                                    fpbVar4.d(true);
                                }
                                e0b e0bVar2 = wz6Var3.T;
                                if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                    fpbVar3.n = z7;
                                    fpbVar3.o = z8;
                                    fpbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            boolean z9 = xz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < xz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z9) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7((Object) xz6Var2, (Object) arrayList, z9, (byte) 29);
                                oi5 oi5Var = new oi5((Object) xz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? x51.b0(xz6Var2).L(R.raw.contact_check, qo6.G(i2, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j() : x51.b0(xz6Var2).J(R.raw.chats_archived, qo6.G(i2, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j()).w = new dt6((Object) xz6Var2, (Object) zArr2, (byte) 13);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, qo6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: uz6
                public final /* synthetic */ xz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    int i2;
                    byte b3 = r2;
                    oz0 oz0Var = oz0.H;
                    xz6 xz6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = xz6Var.H;
                            if (z && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i3 = -xz6Var.J;
                                xz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = xz6Var.x;
                                boolean z2 = !z;
                                xz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                wz6 wz6Var2 = xz6Var.V;
                                boolean z3 = xz6Var.H;
                                boolean z4 = xz6Var.I;
                                c0b c0bVar = wz6Var2.S;
                                if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                    fpbVar2.n = z3;
                                    fpbVar2.o = z4;
                                    fpbVar2.d(true);
                                }
                                e0b e0bVar = wz6Var2.T;
                                if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                    fpbVar.n = z3;
                                    fpbVar.o = z4;
                                    fpbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = xz6Var.I;
                            if (z5 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = xz6Var.y;
                                boolean z6 = !z5;
                                xz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                wz6 wz6Var3 = xz6Var.V;
                                boolean z7 = xz6Var.H;
                                boolean z8 = xz6Var.I;
                                c0b c0bVar2 = wz6Var3.S;
                                if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                    fpbVar4.n = z7;
                                    fpbVar4.o = z8;
                                    fpbVar4.d(true);
                                }
                                e0b e0bVar2 = wz6Var3.T;
                                if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                    fpbVar3.n = z7;
                                    fpbVar3.o = z8;
                                    fpbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            boolean z9 = xz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < xz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z9) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7((Object) xz6Var2, (Object) arrayList, z9, (byte) 29);
                                oi5 oi5Var = new oi5((Object) xz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? x51.b0(xz6Var2).L(R.raw.contact_check, qo6.G(i2, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j() : x51.b0(xz6Var2).J(R.raw.chats_archived, qo6.G(i2, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j()).w = new dt6((Object) xz6Var2, (Object) zArr2, (byte) 13);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, qo6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            u4b u4bVar = this.s;
            c8 d = u4bVar.d(6, 0, null, qo6.M0(2131748292, null), true, true, u4bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: uz6
                public final /* synthetic */ xz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    int i2;
                    byte b32 = b3;
                    oz0 oz0Var = oz0.H;
                    xz6 xz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = xz6Var.H;
                            if (z && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i3 = -xz6Var.J;
                                xz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = xz6Var.x;
                                boolean z2 = !z;
                                xz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                wz6 wz6Var2 = xz6Var.V;
                                boolean z3 = xz6Var.H;
                                boolean z4 = xz6Var.I;
                                c0b c0bVar = wz6Var2.S;
                                if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                    fpbVar2.n = z3;
                                    fpbVar2.o = z4;
                                    fpbVar2.d(true);
                                }
                                e0b e0bVar = wz6Var2.T;
                                if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                    fpbVar.n = z3;
                                    fpbVar.o = z4;
                                    fpbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = xz6Var.I;
                            if (z5 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = xz6Var.y;
                                boolean z6 = !z5;
                                xz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                wz6 wz6Var3 = xz6Var.V;
                                boolean z7 = xz6Var.H;
                                boolean z8 = xz6Var.I;
                                c0b c0bVar2 = wz6Var3.S;
                                if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                    fpbVar4.n = z7;
                                    fpbVar4.o = z8;
                                    fpbVar4.d(true);
                                }
                                e0b e0bVar2 = wz6Var3.T;
                                if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                    fpbVar3.n = z7;
                                    fpbVar3.o = z8;
                                    fpbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            boolean z9 = xz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < xz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z9) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7((Object) xz6Var2, (Object) arrayList, z9, (byte) 29);
                                oi5 oi5Var = new oi5((Object) xz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? x51.b0(xz6Var2).L(R.raw.contact_check, qo6.G(i2, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j() : x51.b0(xz6Var2).J(R.raw.chats_archived, qo6.G(i2, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j()).w = new dt6((Object) xz6Var2, (Object) zArr2, (byte) 13);
                                break;
                            }
                            break;
                    }
                }
            });
            u4b u4bVar2 = this.s;
            c8 d2 = u4bVar2.d(7, 0, null, qo6.M0(2131748291, null), true, true, u4bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: uz6
                public final /* synthetic */ xz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    int i2;
                    byte b32 = b2;
                    oz0 oz0Var = oz0.H;
                    xz6 xz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = xz6Var.H;
                            if (z && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i3 = -xz6Var.J;
                                xz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = xz6Var.x;
                                boolean z2 = !z;
                                xz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                wz6 wz6Var2 = xz6Var.V;
                                boolean z3 = xz6Var.H;
                                boolean z4 = xz6Var.I;
                                c0b c0bVar = wz6Var2.S;
                                if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                    fpbVar2.n = z3;
                                    fpbVar2.o = z4;
                                    fpbVar2.d(true);
                                }
                                e0b e0bVar = wz6Var2.T;
                                if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                    fpbVar.n = z3;
                                    fpbVar.o = z4;
                                    fpbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = xz6Var.I;
                            if (z5 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = xz6Var.y;
                                boolean z6 = !z5;
                                xz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                wz6 wz6Var3 = xz6Var.V;
                                boolean z7 = xz6Var.H;
                                boolean z8 = xz6Var.I;
                                c0b c0bVar2 = wz6Var3.S;
                                if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                    fpbVar4.n = z7;
                                    fpbVar4.o = z8;
                                    fpbVar4.d(true);
                                }
                                e0b e0bVar2 = wz6Var3.T;
                                if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                    fpbVar3.n = z7;
                                    fpbVar3.o = z8;
                                    fpbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            boolean z9 = xz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < xz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z9) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7((Object) xz6Var2, (Object) arrayList, z9, (byte) 29);
                                oi5 oi5Var = new oi5((Object) xz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? x51.b0(xz6Var2).L(R.raw.contact_check, qo6.G(i2, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j() : x51.b0(xz6Var2).J(R.raw.chats_archived, qo6.G(i2, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j()).w = new dt6((Object) xz6Var2, (Object) zArr2, (byte) 13);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        ib5[] ib5VarArr = this.O;
        if (i2 == 1) {
            nw6 nw6Var = new nw6(context, getResourceProvider());
            this.N = nw6Var;
            nw6Var.setClipChildren(false);
            this.N.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
            ib5VarArr[0] = ib5.c(context, getResourceProvider(), hb5.V, 2131746215);
            ib5VarArr[1] = ib5.c(context, getResourceProvider(), hb5.W, 2131746191);
            for (int i3 = 0; i3 < ib5VarArr.length; i3++) {
                ib5VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(ib5VarArr[i3]);
                this.N.j(ib5VarArr[i3], true, false);
            }
            wi0Var = baseSimpleGlass;
            eo0 c = wi0Var.c.c(this.N, r1g.g(getResourceProvider()), false);
            g19.s(c, an.M(28.0f), 7.666f);
            this.N.setBackground(c);
            af6Var.addView(this.N, tzg.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(an.M(16.0f), an.M(8.0f), an.M(16.0f), an.M(8.0f));
            z71 z71Var = new z71(getResourceProvider(), context, true);
            this.R = z71Var;
            z71Var.i(qo6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: uz6
                public final /* synthetic */ xz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fpb fpbVar;
                    fpb fpbVar2;
                    fpb fpbVar3;
                    fpb fpbVar4;
                    int i22;
                    byte b32 = b4;
                    oz0 oz0Var = oz0.H;
                    xz6 xz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = xz6Var.V.U1(null, null);
                            if (U1 != null) {
                                xz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = xz6Var.V.V1(null, null);
                            if (V1 != null) {
                                xz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = xz6Var.H;
                            if (z && !xz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = xz6Var.x;
                                int i32 = -xz6Var.J;
                                xz6Var.J = i32;
                                an.F3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = xz6Var.x;
                                boolean z2 = !z;
                                xz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                wz6 wz6Var2 = xz6Var.V;
                                boolean z3 = xz6Var.H;
                                boolean z4 = xz6Var.I;
                                c0b c0bVar = wz6Var2.S;
                                if (c0bVar != null && (fpbVar2 = c0bVar.s) != null) {
                                    fpbVar2.n = z3;
                                    fpbVar2.o = z4;
                                    fpbVar2.d(true);
                                }
                                e0b e0bVar = wz6Var2.T;
                                if (e0bVar != null && (fpbVar = e0bVar.s) != null) {
                                    fpbVar.n = z3;
                                    fpbVar.o = z4;
                                    fpbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = xz6Var.I;
                            if (z5 && !xz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = xz6Var.y;
                                int i4 = -xz6Var.J;
                                xz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = xz6Var.y;
                                boolean z6 = !z5;
                                xz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                wz6 wz6Var3 = xz6Var.V;
                                boolean z7 = xz6Var.H;
                                boolean z8 = xz6Var.I;
                                c0b c0bVar2 = wz6Var3.S;
                                if (c0bVar2 != null && (fpbVar4 = c0bVar2.s) != null) {
                                    fpbVar4.n = z7;
                                    fpbVar4.o = z8;
                                    fpbVar4.d(true);
                                }
                                e0b e0bVar2 = wz6Var3.T;
                                if (e0bVar2 != null && (fpbVar3 = e0bVar2.s) != null) {
                                    fpbVar3.n = z7;
                                    fpbVar3.o = z8;
                                    fpbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            xz6 xz6Var2 = this.b;
                            pn7 pn7Var = xz6Var2.U;
                            if (pn7Var != null) {
                                pn7Var.run();
                                xz6Var2.U = null;
                            }
                            q51.e();
                            boolean z9 = xz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (xz6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < xz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((vh7) xz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            xz6Var2.V.E(false);
                            if (z9) {
                                xz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                xz6Var2.getMessagesController().S1().q0(xz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                xz6Var2.U = new pn7((Object) xz6Var2, (Object) arrayList, z9, (byte) 29);
                                oi5 oi5Var = new oi5((Object) xz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? x51.b0(xz6Var2).L(R.raw.contact_check, qo6.G(i22, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743336, null), oi5Var).j() : x51.b0(xz6Var2).J(R.raw.chats_archived, qo6.G(i22, "StoryArchived", new Object[0]), qo6.M0(2131743336, null), 5000, false, oi5Var).j()).w = new dt6((Object) xz6Var2, (Object) zArr2, (byte) 13);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, tzg.c(56.0f, -1));
            this.Q.setVisibility(4);
            af6Var.addView(this.Q, tzg.e(-1, 72, 80));
            this.S = new bp0(0, new cs6(this, (byte) 5), d93.h, 320L, false);
            setBulletinDelegate(new i00(this, (byte) 14));
        } else {
            wi0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(wi0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(wi0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        nw6 nw6Var2 = this.N;
        af6Var.addView(view4, nw6Var2 != null ? af6Var.indexOfChild(nw6Var2) : af6Var.getChildCount(), tzg.e(-1, 0, 80));
        wi0Var.k(af6Var, this.simpleActionBar, getResourceProvider());
        wi0Var.p = new vi0(this, af6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        o0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(qo6.H(' ', "FoundStories", i));
        }
        j0();
        n0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            nw6 nw6Var3 = this.N;
            if (nw6Var3 != null && this.P != r13) {
                this.P = r13;
                nw6Var3.r(ib5VarArr[r13], false);
            }
        }
        return af6Var;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            wz6 wz6Var = this.V;
            if (wz6Var != null) {
                wz6Var.setUserInfo(userFull);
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
        if (!this.V.A0()) {
            return false;
        }
        wz6 wz6Var = this.V;
        return wz6Var.getSelectedTab() == wz6Var.z0.getFirstTabId();
    }

    public final void j0() {
        if (this.V == null) {
            return;
        }
        int i = 0;
        int M = this.N != null ? an.M(72.0f) : 0;
        wz6 wz6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = s1b.i2;
        wz6Var.o1(wi0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - an.M(6.666f), wi0.g(this.mSystemInsets.b), wi0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + an.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < an.M(40.0f) && M <= 0) {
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
        float M = an.M(72.0f) + this.mSystemInsets.d;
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
        wz6 wz6Var = this.V;
        if (wz6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = wz6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = qo6.a0;
            if (closestTab == 8 || closestTab == 9) {
                c8 c8Var = this.M;
                if (c8Var != null) {
                    c8Var.setEnabled(this.V.t());
                    c8 c8Var2 = this.M;
                    c8Var2.setAlpha(c8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                c8 c8Var3 = this.L;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.V.s());
                    c8 c8Var4 = this.L;
                    c8Var4.setAlpha(c8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int X = this.V.X(closestTab);
                if (this.a == 3) {
                    if (X > 0) {
                        m0(qo6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    m0(X > 0 ? qo6.G(X, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    m0(X > 0 ? qo6.G(X, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                o0(true);
                u4b u4bVar = this.s;
                if (u4bVar != null) {
                    u4bVar.Y(X > 0, true);
                }
                z71 z71Var = this.R;
                if (z71Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        z71Var.i(qo6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        z71Var.i(qo6.M0(2131745471, null), z2, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    boolean z3 = X > 0;
                    c8Var5.setEnabled(z3);
                    this.K.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                m0(qo6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            m0(qo6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            m0(qo6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            m0(qo6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        m0(qo6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        m0(qo6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        m0(qo6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        m0(qo6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        m0(qo6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        m0(qo6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        lp7 N0 = kq7.w1(this.currentAccount).N0(this.e);
                        m0(qo6.G(N0 == null ? 0 : N0.b.size() + N0.c, "Channels", new Object[0]));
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
                str = qo6.M0(2131746198, null);
            } else if (i == 1) {
                wz6 wz6Var = this.V;
                if (wz6Var != null && wz6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = qo6.M0(z2 ? 2131746198 : 2131746219, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = qo6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = qo6.M0(2131747937, null);
                } else if (dm3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : null;
                    if (b2 != null) {
                        str = b03.m(0, b2.first_name, b2.last_name);
                    }
                    str = null;
                } else if (dm3.D(j)) {
                    TLRPC.User b22 = getMessagesController().b2(Long.valueOf(j));
                    if (b22 != null) {
                        str = b22.self ? qo6.M0(2131745463, null) : b03.m(0, b22.first_name, b22.last_name);
                    }
                    str = null;
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = qo6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        n4b n4bVar = this.simpleActionBar;
        if (!z) {
            n4bVar.setTitle(str2);
            return;
        }
        n4bVar.getClass();
        d93 d93Var = d93.h;
        if (n4bVar.N()) {
            n4bVar.c.f(str2, z3, 320L, d93Var);
        } else {
            n4bVar.setTitle(str2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            wz6 wz6Var = this.V;
            if (!wz6Var.r1) {
                return super.onBackPressed(z);
            }
            if (z) {
                wz6Var.E(false);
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
        getNotificationCenter().b(this, e38.G0);
        getNotificationCenter().b(this, e38.o5);
        getNotificationCenter().b(this, e38.c3);
        if (dm3.D(this.e) && this.f == 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (zfe.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        k1b k1bVar = this.b;
        if (k1bVar == null) {
            k1bVar = new k1b(this);
            this.b = k1bVar;
        }
        k1bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.G0);
        getNotificationCenter().n(this, e38.o5);
        getNotificationCenter().n(this, e38.c3);
        pn7 pn7Var = this.U;
        if (pn7Var != null) {
            this.U = null;
            an.h3(pn7Var);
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
