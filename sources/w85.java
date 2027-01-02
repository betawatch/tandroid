// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w85 extends e implements fq7 {
    public vja a;
    public ogf b;
    public t51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public dib n;
    public boolean r;
    public boolean s;
    public int w;

    public w85() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i >= iArr2.length) {
                return;
            }
            this.e[i] = md6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 24));
        this.a = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        t51 t51Var = new t51(this, new c55(this, (byte) 5));
        this.c = t51Var;
        t51Var.n = true;
        dib dibVar = this.n;
        t51Var.j(dibVar == null ? null : dibVar.recipients);
        ogf ogfVar = new ogf(this, new zu4((Object) this, (byte) 9), new v85(this, (byte) 2), null);
        this.b = ogfVar;
        ogfVar.z1();
        this.b.setSectionsDrawBackground(true);
        ogf ogfVar2 = this.b;
        ogfVar2.j3.r = false;
        frameLayout.addView(ogfVar2, f2i.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        if (i != jq7.H1) {
            if (i == jq7.G0) {
                j0();
            }
        } else {
            ogf ogfVar = this.b;
            if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
                jgfVar.O(true);
            }
            e0(true);
        }
    }

    public final void e0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(h0(), z);
    }

    public final void g0(ArrayList arrayList, jgf jgfVar) {
        String M0 = md6.M0(2131752718, null);
        String M02 = md6.M0(2131752716, null);
        zef zefVar = new zef(2);
        zefVar.m = M0;
        zefVar.p = M02;
        zefVar.n = "RestrictedEmoji";
        zefVar.o = "👋";
        arrayList.add(zefVar);
        zef i = zef.i(1, md6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zef.E(null));
        if (this.r) {
            o29 d = p29.f(this.currentAccount).d("hello");
            if (d != null) {
                zef zefVar2 = new zef(17);
                zefVar2.H = d;
                arrayList.add(zefVar2);
            } else {
                zef c = zef.c(2, R.drawable.msg2_chats_add, md6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zef.E(null));
            arrayList.add(zef.v(md6.M0(2131752631, null)));
            zef y = zef.y(3, md6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            zef y2 = zef.y(4, md6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(zef.E(null));
            this.c.a(arrayList, jgfVar, true);
            arrayList.add(zef.E(md6.M0(2131752713, null)));
            arrayList.add(zef.v(md6.M0(2131752715, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    i2 = -1;
                    break;
                } else if (iArr[i2] == this.w) {
                    break;
                } else {
                    i2++;
                }
            }
            ik3 ik3Var = new ik3(this, (byte) 16);
            zef zefVar3 = new zef(14);
            zefVar3.q = this.e;
            zefVar3.A = i2;
            zefVar3.D = ik3Var;
            zefVar3.C = -1L;
            arrayList.add(zefVar3);
            arrayList.add(zef.E(md6.M0(2131752714, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    public final boolean h0() {
        t51 t51Var;
        if (this.f) {
            boolean z = this.r;
            dib dibVar = this.n;
            if (z != (dibVar != null) || (z && dibVar != null && (dibVar.no_activity_days != this.w || dibVar.recipients.exclude_selected != this.s || ((t51Var = this.c) != null && t51Var.g())))) {
                return true;
            }
        }
        return false;
    }

    public final void i0() {
        if (this.a.y.f) {
            return;
        }
        if (!h0()) {
            finishFragment();
            return;
        }
        o29 d = p29.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                yx0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.h;
                this.h = i;
                pm.F3(i, K1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        czd czdVar = new czd();
        if (this.r) {
            eyb eybVar = new eyb();
            czdVar.message = eybVar;
            eybVar.shortcut_id = d.a;
            eybVar.recipients = this.c.e();
            czdVar.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                dib dibVar = new dib();
                c2.business_greeting_message = dibVar;
                dibVar.shortcut_id = d.a;
                dibVar.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(czdVar, new jg(this, (byte) 28));
        getMessagesStorage().r2(c2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        jgf jgfVar;
        if (this.f) {
            return;
        }
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        dib dibVar = c2.business_greeting_message;
        this.n = dibVar;
        this.r = dibVar != null;
        this.w = dibVar != null ? dibVar.no_activity_days : 7;
        this.s = dibVar != null ? dibVar.recipients.exclude_selected : true;
        t51 t51Var = this.c;
        if (t51Var != null) {
            t51Var.j(dibVar == null ? null : dibVar.recipients);
        }
        ogf ogfVar = this.b;
        if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
            jgfVar.O(true);
        }
        e0(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!h0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                i0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131752711, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new v85(this, b));
            alertDialog$Builder.g(md6.M0(2131747112, null), new v85(this, (byte) 1));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.H1);
        getNotificationCenter().b(this, jq7.G0);
        p29.f(this.currentAccount).h();
        j0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.H1);
        getNotificationCenter().n(this, jq7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
