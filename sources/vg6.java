// default package

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vg6 extends e implements as7 {
    public boolean E;
    public int F;
    public boolean G;
    public qfc a;
    public era b;
    public boolean c;
    public FrameLayout d;
    public o52 e;
    public FrameLayout f;
    public ng6 h;
    public zk2 n;
    public kc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public vg6() {
        super(null);
        this.F = -4;
    }

    public final void Z(boolean z) {
        if (this.b != null) {
            this.b.a(a0(), z);
            qfc qfcVar = this.a;
            if (qfcVar == null || qfcVar.g3 == null) {
                return;
            }
            if (this.G != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.g3.O(true);
            }
        }
    }

    public final boolean a0() {
        TLRPC.GeoPoint geoPoint;
        if (((this.x == null && TextUtils.isEmpty(this.y)) ? false : true) != (this.w != null)) {
            return true;
        }
        boolean z = (this.x == null && TextUtils.isEmpty(this.y)) ? false : true;
        TLRPC.TL_businessLocation tL_businessLocation = this.w;
        if (z != ((tL_businessLocation == null || (tL_businessLocation.geo_point instanceof TLRPC.TL_geoPointEmpty)) ? false : true)) {
            return true;
        }
        if (!TextUtils.equals(this.y, tL_businessLocation != null ? tL_businessLocation.address : "")) {
            return true;
        }
        TLRPC.GeoPoint geoPoint2 = this.x;
        boolean z2 = geoPoint2 != null;
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w;
        if (z2 != ((tL_businessLocation2 == null || tL_businessLocation2.geo_point == null) ? false : true)) {
            return true;
        }
        return geoPoint2 != null && (tL_businessLocation2 == null || (geoPoint = tL_businessLocation2.geo_point) == null || !((geoPoint instanceof TLRPC.TL_geoPointEmpty) || (geoPoint2.lat == geoPoint.lat && geoPoint2._long == geoPoint._long)));
    }

    public final void b0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!a0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                wx0.E.a();
                o52 o52Var = this.e;
                int i = -this.F;
                this.F = i;
                pl.C3(i, o52Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
        if (!z) {
            if (this.x != null) {
                updatebusinesslocation.flags |= 2;
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                updatebusinesslocation.geo_point = tL_inputGeoPoint;
                TLRPC.GeoPoint geoPoint = this.x;
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
            }
            updatebusinesslocation.flags |= 1;
            updatebusinesslocation.address = this.y;
            if (Y1 != null) {
                Y1.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                Y1.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = Y1.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -3;
            Y1.business_location = null;
        }
        getConnectionsManager().sendRequest(updatebusinesslocation, new ig6(this, b));
        getMessagesStorage().m2(Y1, false);
    }

    public final void c0() {
        String str;
        lfc lfcVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = Y1.business_location;
        this.w = tL_businessLocation;
        if (tL_businessLocation != null) {
            this.x = tL_businessLocation.geo_point;
            str = tL_businessLocation.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        o52 o52Var = this.e;
        if (o52Var != null) {
            this.c = true;
            o52Var.setText(str);
            o52 o52Var2 = this.e;
            o52Var2.setSelection(o52Var2.getText().length());
            this.c = false;
        }
        d0();
        qfc qfcVar = this.a;
        if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
        this.s = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qf6.M0(2131752671, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 4));
        this.b = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        o52 o52Var = new o52(this, getParentActivity());
        this.e = o52Var;
        o52Var.setTextSize(1, 17.0f);
        uub.D(this.e, wtb.H6, null);
        o52 o52Var2 = this.e;
        int i = wtb.G6;
        uub.X(o52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, pl.M(42.0f), 0);
        this.e.setGravity((qf6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(qf6.M0(2131752670, null));
        uub.v(this.e, i, null);
        this.e.setCursorSize(pl.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new b7(this, (byte) 26));
        this.e.setFilters(new InputFilter[]{new lg6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, sye.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), frameLayout3);
        o52 o52Var3 = this.e;
        if (o52Var3 != null) {
            this.c = true;
            o52Var3.setText(this.y);
            o52 o52Var4 = this.e;
            o52Var4.setSelection(o52Var4.getText().length());
            this.c = false;
        }
        this.r = new kc0((byte) 6, context, this);
        cmb c = nr3.c(0.2f, wtb.Gc);
        stb resourceProvider = getResourceProvider();
        c.m = i;
        c.o = resourceProvider;
        c.t = true;
        c.k = this.r.getImageReceiver();
        zk2 zk2Var = new zk2(c);
        this.n = zk2Var;
        zk2Var.setCallback(this.r);
        uub.h(i2, getResourceProvider(), this.r);
        this.h = new ng6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, sye.c(-1.0f, -1));
        this.f.addView(this.h, sye.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        d0();
        qfc qfcVar = new qfc(this, new ax4((Object) this, (byte) 15), new bg6(this, b), null);
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.a;
        qfcVar2.g3.r = false;
        frameLayout.addView(qfcVar2, sye.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        kc0 kc0Var;
        ng6 ng6Var = this.h;
        if (ng6Var == null || (kc0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            kc0Var.setImageBitmap(null);
            return;
        }
        ng6Var.setAlpha(0.0f);
        this.h.setTranslationY(-pl.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? pl.q.x : this.r.getMeasuredWidth();
        float f = pl.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        kc0 kc0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        kc0Var2.q(er5.p(b4d.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * es7.O3, 15, min)), dq1.o(i, "_240"), this.n, null);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.E0) {
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!a0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qf6.M0(2131743474, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131752663, null);
            alertDialog$Builder.j(qf6.M0(2131754201, null), new bg6(this, b));
            alertDialog$Builder.g(qf6.M0(2131747294, null), new bg6(this, (byte) 2));
            showDialog(qdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.E0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.E0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
