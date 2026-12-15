// default package

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y20 extends p7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                nm3 nm3Var = (nm3) obj;
                t7 t7Var = nm3Var.F1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (nm3Var.p2 == null) {
                    return true;
                }
                nm3Var.finishFragment();
                return false;
            case 19:
                ((ei8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // p7
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                nm3 nm3Var = (nm3) this.b;
                aVar = ((e) nm3Var).actionBar;
                return !aVar.C() && nm3Var.X3 == null;
            default:
                return super.c();
        }
    }

    @Override // p7
    public final Animator e() {
        switch (this.a) {
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    fva fvaVar = profileActivity.U0;
                    fvaVar.e.clearFocus();
                    bm.w1(fvaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.w3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override // p7
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                s6d s6dVar = wallpapersListActivity.I;
                s6dVar.n = null;
                s6dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(fi6.M0(2131745456, null));
                break;
        }
    }

    @Override // p7
    public final void h() {
        j45 j45Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p30 p30Var = (p30) obj;
                if (p30Var.m1) {
                    p30Var.l1 = false;
                    p30Var.m1 = false;
                    p30Var.p0 = true;
                    p30Var.p1.E(null);
                    t7 t7Var = p30Var.Z1;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                ih1 ih1Var = (ih1) obj;
                ih1Var.x0 = "";
                ih1Var.J.setVisibility(0);
                if (ih1Var.V) {
                    ih1Var.V = false;
                    ih1Var.Y0(true);
                    break;
                }
                break;
            case 2:
                h52 h52Var = (h52) obj;
                h52Var.n0 = false;
                h52Var.S.setVisibility(0);
                v42 v42Var = h52Var.K;
                fg9 adapter = v42Var.getAdapter();
                z42 z42Var = h52Var.M;
                if (adapter != z42Var) {
                    v42Var.setAdapter(z42Var);
                    int i = h52Var.o0;
                    if (i != -1 && i < z42Var.b()) {
                        h52Var.Q.g1(h52Var.o0, h52Var.p0);
                    }
                }
                h52Var.o0 = -1;
                z42Var.f();
                h52Var.P.Y(null, true);
                break;
            case 3:
                i62 i62Var = (i62) obj;
                i62Var.u0 = false;
                i62Var.v0 = false;
                i62Var.i0.G(null);
                i62Var.y0();
                i62Var.g0.setVisibility(0);
                i62Var.e0.setVisibility(0);
                i62Var.h0.setVisibility(8);
                i62Var.L.setVisibility(8);
                i62Var.z0();
                break;
            case 4:
                pc2 pc2Var = (pc2) obj;
                pc2Var.e.F(null);
                pc2Var.O = false;
                pc2Var.b.setAdapter(pc2Var.a);
                pc2Var.a.f();
                pc2Var.b.setFastScrollVisible(true);
                pc2Var.b.setVerticalScrollBarEnabled(false);
                pc2Var.d.setShowAtCenter(false);
                pc2Var.d.b();
                break;
            case 5:
                ji2 ji2Var = (ji2) obj;
                ji2Var.e.F(null);
                ji2Var.o1 = false;
                cv cvVar = ji2Var.c;
                cvVar.X1 = false;
                cvVar.Y1 = false;
                cvVar.setAdapter(ji2Var.a);
                ji2Var.a.f();
                ji2Var.c.setFastScrollVisible(true);
                ji2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                mj2 mj2Var = (mj2) obj;
                mj2Var.n = null;
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.c0 = null;
                contactsActivity.E = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.f0();
                break;
            case 8:
                b13 b13Var = (b13) obj;
                z42 z42Var2 = b13Var.d;
                z42Var2.getClass();
                z42Var2.e = null;
                b13Var.f = false;
                b13Var.e = false;
                b13Var.a.setAdapter(b13Var.c);
                b13Var.a.setFastScrollVisible(true);
                break;
            case 9:
                wi3 wi3Var = (wi3) obj;
                wi3Var.a.getActionBar().r(false);
                wi3Var.b.getSimpleActionBar().x(false);
                break;
            case 10:
                nm3 nm3Var = (nm3) obj;
                am3 am3Var = nm3Var.Y;
                if (am3Var != null) {
                    ArrayList arrayList = am3Var.H;
                    if (!arrayList.isEmpty() && am3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((nl4) arrayList.get(i2)).h) {
                                ((rl3) am3Var.J).a((nl4) arrayList.get(i2));
                            }
                        }
                    }
                }
                nm3Var.l2 = false;
                nm3Var.m2 = false;
                mm3 mm3Var = nm3Var.f0[0];
                if (mm3Var != null) {
                    mm3Var.a.setEmptyView(nm3Var.Y2 == 0 ? mm3Var.x : null);
                    nm3Var.l5(false, false, true, false);
                }
                nm3Var.x5(false, false);
                ov7.e().k(ov7.w4, Boolean.TRUE);
                nm3Var.Y.setCloseButtonVisible(false);
                nm3Var.w5(true);
                nm3Var.X2();
                j45Var = ((e) nm3Var).glassEngine;
                j45Var.g();
                break;
            case 11:
                ((r25) obj).Y0(null);
                break;
            case 12:
                uj5 uj5Var = (uj5) obj;
                if (uj5Var.N) {
                    uj5Var.f.E(null);
                    uj5Var.N = false;
                    uj5Var.d.setAdapter(uj5Var.e);
                    break;
                }
                break;
            case 13:
                ((qy5) obj).d0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                lj6 lj6Var = (lj6) obj;
                lj6Var.u0 = false;
                lj6Var.v0 = false;
                lj6Var.T.G(null);
                lj6Var.P0();
                fva fvaVar = lj6Var.W;
                if (fvaVar != null) {
                    fvaVar.setVisibility(0);
                }
                lj6Var.R.setVisibility(0);
                lj6Var.P.setVisibility(0);
                lj6Var.S.setAdapter(null);
                lj6Var.S.setVisibility(8);
                lj6Var.O0(false);
                break;
            case 16:
                v67 v67Var = (v67) ((zv0) obj).b;
                v67Var.y = false;
                v67Var.j(null);
                break;
            case 17:
                pt7 pt7Var = (pt7) obj;
                pt7Var.G = false;
                pt7Var.i0(null);
                pt7Var.k0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(fi6.M0(2131747857, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                vm9 vm9Var = (vm9) obj;
                vm9Var.f = null;
                if (vm9Var.b != null) {
                    vm9Var.d.setVisibility(8);
                    vm9Var.b.setAdapter(vm9Var.a);
                    break;
                }
                break;
            case 22:
                wka wkaVar = (wka) obj;
                wkaVar.a.a(false, true);
                wkaVar.p0(false, true);
                wkaVar.c.h3.O(false);
                break;
            case 23:
                w2c w2cVar = (w2c) obj;
                w2cVar.d = false;
                w2cVar.e = null;
                w2cVar.a.h3.O(true);
                w2cVar.a.A0(0);
                break;
            case 24:
                ((s9c) obj).y0(false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.H);
                wallpapersListActivity.G.invalidate();
                wallpapersListActivity.I.E(null, true);
                wallpapersListActivity.K.setSearchFieldCaption(null);
                f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0191, code lost:
    
        if (r7.L == false) goto L86;
     */
    @Override // p7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        View H;
        a aVar;
        j45 j45Var;
        z5a z5aVar;
        z5a z5aVar2;
        byte b = this.a;
        bh9 bh9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                p30 p30Var = (p30) obj;
                lb6 lb6Var = p30Var.o1;
                int M0 = lb6Var.M0();
                p30Var.h2 = M0;
                View m = lb6Var.m(M0);
                p30Var.i2 = m == null ? 0 : m.getTop();
                p30Var.m1 = true;
                p30Var.n0(false);
                p30Var.p1.f();
                t7 t7Var = p30Var.Z1;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((ih1) obj).J.setVisibility(8);
                break;
            case 2:
                h52 h52Var = (h52) obj;
                h52Var.n0 = true;
                v42 v42Var = h52Var.K;
                View childAt = v42Var.getChildAt(0);
                if (childAt != null && (H = v42Var.H(childAt)) != null) {
                    bh9Var = v42Var.V(H);
                }
                h52Var.o0 = bh9Var != null ? bh9Var.b() : -1;
                h52Var.p0 = childAt != null ? childAt.getTop() - v42Var.getPaddingTop() : 0;
                h52Var.S.setVisibility(8);
                h52Var.d.A0(h52Var.R.getSearchField(), true);
                break;
            case 3:
                i62 i62Var = (i62) obj;
                i62Var.u0 = true;
                i62Var.d.A0(i62Var.N.getSearchField(), true);
                break;
            case 4:
                pc2 pc2Var = (pc2) obj;
                pc2Var.O = true;
                pc2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((ji2) obj).o1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.E = true;
                contactsActivity.f0();
                break;
            case 8:
                ((b13) obj).f = true;
                break;
            case 9:
                wi3 wi3Var = (wi3) obj;
                wi3Var.a.getActionBar().I("");
                yua simpleActionBar = wi3Var.b.getSimpleActionBar();
                if (simpleActionBar.U(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                wi3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                nm3 nm3Var = (nm3) obj;
                nm3Var.l2 = true;
                t7 t7Var2 = nm3Var.F1;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                nm3Var.i3();
                mm3 mm3Var = nm3Var.f0[0];
                if (mm3Var != null) {
                    if (nm3Var.p2 != null) {
                        mm3Var.a.h1();
                        ul3 ul3Var = nm3Var.D0;
                        if (ul3Var != null) {
                            tc9 tc9Var = ul3Var.b0;
                            if (tc9Var.h1) {
                                tc9Var.h1 = false;
                                tc9Var.Q0(false);
                            }
                        }
                    }
                    if (!nm3Var.n2) {
                        sm5 sm5Var = nm3Var.q0;
                        if (sm5Var != null) {
                            sm5Var.f(true);
                        }
                        sm5 sm5Var2 = nm3Var.r0;
                        if (sm5Var2 != null) {
                            sm5Var2.f(true);
                        }
                    }
                }
                cl3 cl3Var = nm3Var.F0;
                if (cl3Var != null && cl3Var.getPremiumHint() != null) {
                    nm3Var.F0.getPremiumHint().f(true);
                }
                if (!nm3Var.L) {
                    nm3Var.X4(0.0f);
                }
                nm3Var.x5(false, false);
                aVar = ((e) nm3Var).actionBar;
                aVar.setBackButtonContentDescription(fi6.M0(2131754874, null));
                ov7.e().k(ov7.w4, new Object[0]);
                j45Var = ((e) nm3Var).glassEngine;
                j45Var.g();
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null && (z5aVar2 = ul3Var2.e0) != null) {
                    z5aVar2.c = io3.d;
                }
                if (ul3Var2 == null || (z5aVar = ul3Var2.e0) == null || !z5aVar.M()) {
                    ArrayList arrayList = (ArrayList) nm3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!nm3Var.v3) {
                            break;
                        }
                    }
                }
                nm3Var.m2 = true;
                if (!nm3Var.s3) {
                    nm3Var.l5(true, false, true, false);
                }
                nm3Var.Y.setCloseButtonVisible(true);
                nm3Var.w5(true);
                nm3Var.X2();
                break;
            case 11:
                r25 r25Var = (r25) obj;
                ag9 ag9Var = r25Var.j1;
                float W0 = r25Var.W0();
                if (W0 != -3.4028235E38f) {
                    float f = bm.m;
                    if (W0 > f && W0 != Float.MAX_VALUE) {
                        r25Var.i2 = true;
                        ag9Var.B0(0, ((int) (W0 - f)) + 1, f73.h);
                        break;
                    }
                } else {
                    r25Var.i1.g1(1, (bm.m - 1) - ((int) ag9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((lj6) obj).u0 = true;
                break;
            case 16:
                ((v67) ((zv0) obj).b).y = true;
                break;
            case 17:
                ((pt7) obj).G = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                ei8 ei8Var = (ei8) obj;
                ei8Var.a.getActionBar().I("");
                ei8Var.b.getActionBar().I("");
                ei8Var.c.getSearchField().requestFocus();
                break;
            case 22:
                wka wkaVar = (wka) obj;
                wkaVar.a.a(true, true);
                wkaVar.f.J("");
                wkaVar.p0(false, true);
                wkaVar.c.h3.O(false);
                break;
            case 23:
                w2c w2cVar = (w2c) obj;
                w2cVar.d = true;
                w2cVar.a.h3.O(true);
                w2cVar.a.A0(0);
                break;
            case 24:
                s9c s9cVar = (s9c) obj;
                s9cVar.y0(true);
                o9c o9cVar = s9cVar.s0;
                if (!o9cVar.e0.equals("")) {
                    o9cVar.M(o9cVar.e[0], o9cVar.getCurrentPosition(), "", false);
                }
                s9cVar.s0.setAlpha(0.0f);
                s9cVar.s0.q0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.I);
                wallpapersListActivity.G.invalidate();
                break;
        }
    }

    @Override // p7
    public final void j(nl4 nl4Var) {
        switch (this.a) {
            case 2:
                h52 h52Var = (h52) this.b;
                g52 g52Var = h52Var.P;
                g52Var.S.remove(nl4Var);
                g52Var.Y(h52Var.R.getSearchField().getText().toString(), false);
                g52Var.a0(null, null, true);
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ih1 ih1Var = (ih1) obj;
                ih1Var.V = true;
                ih1Var.x0 = editTextBoldCursor.getText().toString();
                ih1Var.Y0(true);
                break;
            case 19:
                ei8 ei8Var = (ei8) obj;
                ei8Var.a.getActionBar().H();
                ei8Var.b.getActionBar().H();
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ag9 ag9Var;
        cv cvVar;
        ul3 ul3Var;
        z5a z5aVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                p30 p30Var = (p30) obj;
                o30 o30Var = p30Var.p1;
                if (length > 0) {
                    o30Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    p30Var.l1 = false;
                    o30Var.E(null);
                    break;
                }
            case 2:
                ((h52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                i62 i62Var = (i62) obj;
                kd kdVar = i62Var.e0;
                cv cvVar2 = i62Var.g0;
                ag9 ag9Var2 = i62Var.h0;
                f62 f62Var = i62Var.i0;
                if (f62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        i62Var.v0 = true;
                        i62Var.N.setShowSearchProgress(true);
                        cvVar2.setVisibility(8);
                        kdVar.setVisibility(8);
                        i62Var.z0();
                        if (ag9Var2.getAdapter() != f62Var) {
                            ag9Var2.setAdapter(f62Var);
                        }
                        ag9Var2.setVisibility(0);
                        i62Var.w0 = f62Var.f.isEmpty();
                        i62Var.y0();
                    } else {
                        cvVar2.setVisibility(0);
                        kdVar.setVisibility(0);
                        ag9Var2.setAdapter(null);
                        i62Var.z0();
                        ag9Var2.setVisibility(8);
                        i62Var.L.setVisibility(8);
                    }
                    f62Var.G(obj2);
                    break;
                }
                break;
            case 4:
                pc2 pc2Var = (pc2) obj;
                if (pc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ag9Var = pc2Var.b) != null) {
                        fg9 adapter = ag9Var.getAdapter();
                        oc2 oc2Var = pc2Var.e;
                        if (adapter != oc2Var) {
                            pc2Var.b.setAdapter(oc2Var);
                            pc2Var.e.f();
                            pc2Var.b.setFastScrollVisible(false);
                            pc2Var.b.setVerticalScrollBarEnabled(true);
                            pc2Var.d.b();
                        }
                    }
                    pc2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                ji2 ji2Var = (ji2) obj;
                if (ji2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = ji2Var.c.getAdapter() == null ? 0 : ji2Var.c.getAdapter().b();
                    ji2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (cvVar = ji2Var.c) != null) {
                        fg9 adapter2 = cvVar.getAdapter();
                        fi2 fi2Var = ji2Var.a;
                        if (adapter2 != fi2Var) {
                            cv cvVar3 = ji2Var.c;
                            cvVar3.X1 = false;
                            cvVar3.Y1 = false;
                            cvVar3.setAdapter(fi2Var);
                            if (b3 == 0) {
                                ji2Var.D0(0);
                            }
                        }
                    }
                    ji2Var.D1.setVisibility(8);
                    ji2Var.C1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                mj2 mj2Var = (mj2) obj;
                mj2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.c0 = obj5;
                    if (obj5.isEmpty()) {
                        contactsActivity.y = false;
                        contactsActivity.h.G(null);
                        ag9 ag9Var3 = contactsActivity.d;
                        if (ag9Var3 != null) {
                            ag9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        ag9 ag9Var4 = contactsActivity.d;
                        if (ag9Var4 != null) {
                            ag9Var4.setAdapter(contactsActivity.h);
                            contactsActivity.d.setSectionsType(0);
                            contactsActivity.h.f();
                            contactsActivity.d.setFastScrollVisible(false);
                            contactsActivity.d.setVerticalScrollBarEnabled(true);
                        }
                        contactsActivity.c.e(true, true);
                        contactsActivity.h.G(obj5);
                        break;
                    }
                }
                break;
            case 8:
                String obj6 = editTextBoldCursor.getText().toString();
                boolean isEmpty = TextUtils.isEmpty(obj6);
                b13 b13Var = (b13) obj;
                z42 z42Var = b13Var.d;
                if (isEmpty) {
                    z42Var.getClass();
                    z42Var.e = null;
                    b13Var.e = false;
                    b13Var.a.setAdapter(b13Var.c);
                    b13Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    z42Var.getClass();
                    if (obj6 == null) {
                        z42Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) z42Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        z42Var.h = timer2;
                        timer2.schedule(new z03(z42Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        b13Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                wi3 wi3Var = (wi3) obj;
                wi3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                wi3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                nm3 nm3Var = (nm3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((ul3Var = nm3Var.D0) != null && (z5aVar = ul3Var.e0) != null && z5aVar.M()) || nm3Var.v3 || nm3Var.L)) {
                    nm3Var.m2 = true;
                    if (!nm3Var.s3) {
                        nm3Var.l5(true, false, true, false);
                    }
                }
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null) {
                    View currentView = ul3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(ul3Var2.N0) ? true : !ul3Var2.h0;
                    ul3Var2.N0 = obj7;
                    ul3Var2.P(currentView, ul3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((r25) obj).Y0(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                uj5 uj5Var = (uj5) obj;
                uj5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != uj5Var.N) {
                    uj5Var.N = z2;
                    ag9 ag9Var5 = uj5Var.d;
                    if (ag9Var5 != null) {
                        ag9Var5.setAdapter(!isEmpty2 ? uj5Var.f : uj5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                qy5 qy5Var = (qy5) obj;
                if (editTextBoldCursor.length() != 0) {
                    qy5Var.y = true;
                    ny5 ny5Var = qy5Var.s;
                    if (!ny5Var.h) {
                        ny5Var.h = true;
                        ny5Var.f();
                    }
                    qy5Var.s.E(editTextBoldCursor.getText().toString());
                    qy5Var.h.setFastScrollVisible(false);
                    qy5Var.h.setVerticalScrollBarEnabled(true);
                    qy5Var.r.e(true, true);
                    qy5Var.r.setStickerType(1);
                    qy5Var.r.d.setText(fi6.M0(2131747813, null));
                    qy5Var.r.e.setText(fi6.M0(2131745447, null));
                    break;
                } else {
                    qy5Var.d0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(obj9);
                int length2 = obj9.length();
                ag9 ag9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ag9Var6 != null) {
                        ag9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (ag9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                lj6 lj6Var = (lj6) obj;
                if (lj6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        lj6Var.v0 = true;
                        lj6Var.r.setShowSearchProgress(true);
                        fva fvaVar = lj6Var.W;
                        if (fvaVar != null) {
                            fvaVar.setVisibility(8);
                        }
                        lj6Var.R.setVisibility(8);
                        lj6Var.P.setVisibility(8);
                        fg9 adapter3 = lj6Var.S.getAdapter();
                        f62 f62Var2 = lj6Var.T;
                        if (adapter3 != f62Var2) {
                            lj6Var.S.setAdapter(f62Var2);
                        }
                        lj6Var.S.setVisibility(0);
                        lj6Var.w0 = lj6Var.T.b() == 0;
                    } else {
                        fva fvaVar2 = lj6Var.W;
                        if (fvaVar2 != null) {
                            fvaVar2.setVisibility(0);
                        }
                        lj6Var.R.setVisibility(0);
                        lj6Var.P.setVisibility(0);
                        lj6Var.S.setAdapter(null);
                        lj6Var.S.setVisibility(8);
                    }
                    lj6Var.P0();
                    lj6Var.Q0();
                    lj6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((v67) ((zv0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((pt7) obj).i0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(fi6.M0(2131747813, "NoResult"));
                        notificationsCustomSettingsActivity.c.b();
                        notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.d);
                        notificationsCustomSettingsActivity.d.f();
                        notificationsCustomSettingsActivity.a.setFastScrollVisible(false);
                        notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(true);
                    }
                    notificationsCustomSettingsActivity.d.F(obj11);
                    break;
                }
                break;
            case 19:
                ei8 ei8Var = (ei8) obj;
                ei8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ei8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                vm9 vm9Var = (vm9) obj;
                if (obj12 == null) {
                    vm9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = vm9Var.f;
                    if (arrayList == null) {
                        vm9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < vm9Var.h.size(); i++) {
                        sec secVar = (sec) vm9Var.h.get(i);
                        if (secVar.d.startsWith(lowerCase)) {
                            vm9Var.f.add(0, secVar);
                        } else if (secVar.d.contains(lowerCase)) {
                            vm9Var.f.add(secVar);
                        }
                    }
                    vm9Var.c.f();
                }
                int length3 = obj12.length();
                ag9 ag9Var7 = vm9Var.b;
                if (length3 != 0) {
                    if (ag9Var7 != null) {
                        ag9Var7.setAdapter(vm9Var.c);
                        break;
                    }
                } else if (ag9Var7 != null) {
                    vm9Var.d.setVisibility(8);
                    vm9Var.b.setAdapter(vm9Var.a);
                    break;
                }
                break;
            case 22:
                ((wka) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                w2c w2cVar = (w2c) obj;
                w2cVar.e = editTextBoldCursor.getText().toString();
                w2cVar.a.h3.O(true);
                w2cVar.a.A0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                o9c o9cVar = ((s9c) obj).s0;
                if (!o9cVar.e0.equals(obj13)) {
                    o9cVar.M(o9cVar.e[0], o9cVar.getCurrentPosition(), obj13, false);
                    break;
                }
                break;
            case 25:
                ((WallpapersListActivity) obj).I.E(editTextBoldCursor.getText().toString(), false);
                break;
        }
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r(nl4 nl4Var) {
    }
}
