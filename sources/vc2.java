// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vc2 extends e implements fq7 {
    public t39 H;
    public final ArrayList I;
    public jlb a;
    public nlb b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public a89 f;
    public uc2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public t39 x;
    public t39 y;

    public vc2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.I = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(md6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        bh5 bh5Var = new bh5(context);
        bh5Var.setText(md6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        t39 t39Var = new t39(context, null);
        this.x = t39Var;
        final byte b2 = 0;
        t39Var.c(md6.M0(2131754244, null), false, true);
        t39 t39Var2 = new t39(context, null);
        this.y = t39Var2;
        t39Var2.c(md6.M0(2131744784, null), false, true);
        t39 t39Var3 = new t39(context, null);
        this.H = t39Var3;
        t39Var3.c(md6.M0(2131747711, null), false, false);
        this.r.addView(bh5Var, f2i.o(-1, -2));
        this.r.addView(this.x, f2i.o(-1, -2));
        this.r.addView(this.y, f2i.o(-1, -2));
        this.r.addView(this.H, f2i.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ vc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final vc2 vc2Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 2;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                vc2 vc2Var2 = vc2Var;
                                switch (b5) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ vc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                final vc2 vc2Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 2;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        final byte b3 = 2;
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ vc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final vc2 vc2Var = this.b;
                switch (b32) {
                    case 0:
                        final byte b4 = 2;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b5 = 1;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 0;
                        pm.h3(new Runnable() { // from class: tc2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b6;
                                vc2 vc2Var2 = vc2Var;
                                switch (b52) {
                                    case 0:
                                        vc2Var2.g0(2, true);
                                        break;
                                    case 1:
                                        vc2Var2.g0(1, true);
                                        break;
                                    default:
                                        vc2Var2.g0(0, true);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        t39 t39Var4 = this.x;
        int i = eve.X5;
        int v0 = eve.v0(null, i, false);
        int i2 = eve.c6;
        fwe.R(t39Var4, eve.e0(v0, eve.v0(null, i2, false)), fwe.M(i), fwe.M(i2), null);
        fwe.R(this.y, eve.e0(eve.v0(null, i, false), eve.v0(null, i2, false)), fwe.M(i), fwe.M(i2), null);
        fwe.R(this.H, eve.e0(eve.v0(null, i, false), eve.v0(null, i2, false)), fwe.M(i), fwe.M(i2), null);
        g0(this.w, false);
        a89 a89Var = new a89(context, null);
        this.f = a89Var;
        a89Var.setLayoutManager(new h66());
        a89 a89Var2 = this.f;
        uc2 uc2Var = new uc2(b2, context, this);
        this.h = uc2Var;
        a89Var2.setAdapter(uc2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, f2i.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == jq7.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
                return;
            }
            if (i == jq7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                hm5 hm5Var = this.parentLayout;
                if (hm5Var == null || hm5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    public final void g0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                t39 t39Var = (t39) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                t39Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        tfb tfbVar = (tfb) obj;
                        if (tfbVar.reaction.equals("👍") || tfbVar.reaction.equals("👎")) {
                            this.d.add(tfbVar.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((tfb) arrayList2.get(0)).reaction);
                        this.d.add(((tfb) arrayList2.get(1)).reaction);
                    }
                }
                uc2 uc2Var = this.h;
                if (uc2Var != null && z) {
                    uc2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                uc2 uc2Var2 = this.h;
                if (uc2Var2 != null && z) {
                    uc2Var2.q(2, arrayList2.size() + 1);
                }
            }
            uc2 uc2Var3 = this.h;
            if (uc2Var3 != null && z) {
                uc2Var3.g(1);
            }
            uc2 uc2Var4 = this.h;
            if (uc2Var4 == null || z) {
                return;
            }
            uc2Var4.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 4), eve.X5, eve.A6, eve.t6, eve.c6, eve.U6, eve.v6, eve.j7, eve.Z5, eve.a6, eve.I6, eve.J6, eve.K6, eve.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rd7 messagesController = getMessagesController();
        long j = this.c;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            jlb S = hg7.c0(this.currentAccount).S(j);
            this.a = S;
            if (S == null) {
                return false;
            }
            getMessagesController().f4(true, this.a);
            if (this.b == null) {
                nlb J0 = hg7.c0(this.currentAccount).J0(this.c, lc2.T(this.a), new CountDownLatch(1), false, false, 0);
                this.b = J0;
                if (J0 == null) {
                    return false;
                }
            }
        }
        getNotificationCenter().b(this, jq7.e5);
        getNotificationCenter().b(this, jq7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rd7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        mfe mfeVar = new mfe();
        long j = this.c;
        mfeVar.peer = messagesController.n1(-j);
        if (i == 2) {
            mfeVar.available_reactions = new hob();
        } else if (i == 0) {
            mfeVar.available_reactions = new gob();
        } else {
            iob iobVar = new iob();
            mfeVar.available_reactions = iobVar;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                eqc eqcVar = new eqc();
                eqcVar.emoticon = (String) arrayList.get(i2);
                iobVar.reactions.add(eqcVar);
            }
        }
        messagesController.getConnectionsManager().sendRequest(mfeVar, new r97((Object) messagesController, j, (Object) mfeVar, (byte) 7));
        getNotificationCenter().n(this, jq7.e5);
        getNotificationCenter().n(this, jq7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
