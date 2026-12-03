// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ zwa(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x043b, code lost:
    
        if (r0.C1(r2) == false) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03fa, code lost:
    
        if (r2 != null) goto L224;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique v1;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z3;
        boolean z4;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z5;
        boolean z6;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        TLRPC.Message message;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique v12;
        TLRPC.Peer peer;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        byte b = 26;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                this.b.H1();
                break;
            case 1:
                this.b.onBackPressed();
                break;
            case 2:
                c0b c0bVar = this.b.G2;
                c0bVar.h.e();
                c0bVar.i.e();
                c0bVar.j.e();
                c0bVar.k.e();
                break;
            case 3:
                this.b.M1();
                break;
            case 4:
                q0b q0bVar = this.b;
                iwc iwcVar = q0bVar.Y2;
                if (iwcVar != null) {
                    q0bVar.dismiss();
                    ol.e3(new foa((Object) iwcVar, (byte) 7), 250L);
                    break;
                }
                break;
            case 5:
                this.b.a2();
                break;
            case 6:
                this.b.M1();
                break;
            case 7:
                q0b q0bVar2 = this.b;
                if (q0bVar2.v1() != null && q0bVar2.v1().host_id != null) {
                    q0bVar2.N1();
                    break;
                } else {
                    wt2.v(null, 2131749770, q0bVar2.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                q0b q0bVar3 = this.b;
                q0bVar3.P2 = true;
                q0bVar3.v2(false);
                break;
            case 9:
                q0b q0bVar4 = this.b;
                q0bVar4.P2 = true;
                q0bVar4.v2(false);
                break;
            case 10:
                this.b.onBackPressed();
                break;
            case 11:
                this.b.g1();
                break;
            case 12:
                this.b.H1();
                break;
            case 13:
                this.b.onBackPressed();
                break;
            case 14:
                this.b.Y1();
                break;
            case 15:
                this.b.onBackPressed();
                break;
            case 16:
                this.b.O1(true);
                break;
            case 17:
                this.b.dismiss();
                break;
            case 18:
                this.b.Y1();
                break;
            case 19:
                q0b q0bVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    a61 a61Var = q0bVar5.b2;
                    a61Var.i(pf6.M0(2131749725, null), true, true);
                    a61Var.g(null, true);
                    a61Var.setOnClickListener(new sya(q0bVar5, (byte) 2));
                    q0bVar5.W1.i(3, pf6.M0(2131749717, null), pf6.M0(2131749718, null), null);
                    q0bVar5.u2(3, true, null);
                    break;
                }
                break;
            case 20:
                q0b q0bVar6 = this.b;
                if (!q0bVar6.b2.R) {
                    q0bVar6.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final q0b q0bVar7 = this.b;
                final TL_stars.TL_starGiftUnique v13 = q0bVar7.v1();
                if (v13 != null && !TextUtils.isEmpty(v13.slug)) {
                    final boolean z7 = v13.host_id == null;
                    if (q0bVar7.q3 == null) {
                        q0bVar7.q3 = Boolean.valueOf(!z7);
                    }
                    q0bVar7.l2(v13, z7);
                    final int i3 = q0bVar7.p3 + 1;
                    q0bVar7.p3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? zg7.s1(q0bVar7.a).j1(ygc.h(q0bVar7.a).e()) : null;
                    displaystargift.slug = v13.slug;
                    ConnectionsManager.getInstance(q0bVar7.a).sendRequestTyped(displaystargift, new pc(objArr == true ? 1 : 0), new jic() { // from class: fxa
                        @Override // jic
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            q0b q0bVar8 = q0b.this;
                            if (z8) {
                                q0bVar8.q3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i3 != q0bVar8.p3) {
                                return;
                            }
                            q0bVar8.l2(v13, q0bVar8.q3.booleanValue());
                            q0bVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                q0b q0bVar8 = this.b;
                String q1 = q0bVar8.q1();
                TL_stars.TL_starGiftUnique v14 = q0bVar8.v1();
                q0bVar8.P1.getLocationInWindow(new int[2]);
                cy5 I = cy5.I(q0bVar8.P1, q0bVar8.H0, view);
                boolean z8 = (q0bVar8.v1() == null || !q0b.B1(q0bVar8.a, uh3.n(q0bVar8.v1().owner_id)) || !(q0bVar8.x2 instanceof t2b) || q0bVar8.w2 == null || q0bVar8.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = q0bVar8.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, pf6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new bxa(q0bVar8, (byte) 17), z8);
                I.l(R.drawable.outline_craft, pf6.M0(2131749739, null), new bxa(q0bVar8, (byte) 24), q0bVar8.a1());
                I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 25), (q0bVar8.v1() == null || !q0b.B1(q0bVar8.a, uh3.n(q0bVar8.v1().owner_id)) || q0bVar8.v1().resell_amount == null || gy7.y(q0bVar8.v1())) ? false : true);
                I.l(R.drawable.msg_link, pf6.M0(2131751719, null), new lxa(q0bVar8, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, pf6.M0(2131745174, null), new bxa(q0bVar8, b), q1 != null);
                if (q0bVar8.Z2 == null) {
                    int i4 = q0bVar8.a;
                    TL_stars.TL_starGiftUnique v15 = q0bVar8.v1();
                    boolean z9 = (q0bVar8.W2 == null && !q0bVar8.z1(q0bVar8.v1()) && ((v12 = q0bVar8.v1()) == null || (peer = v12.host_id) == null || uh3.n(peer) != ygc.h(q0bVar8.a).e())) ? false : true;
                    HashMap hashMap = tx7.a;
                    if (v15 != null && !TextUtils.isEmpty(v15.gift_address) && !TextUtils.isEmpty(v15.owner_address) && !TextUtils.isEmpty(v15.slug) && !z9) {
                        j = 0;
                        if (v15.offer_min_amount > 0 && (((arrayList = v15.resell_amount) == null || arrayList.isEmpty()) && zg7.s1(i4).l4.v0.f)) {
                            long n = uh3.n(v15.owner_id);
                            if ((n == 0 || n != ygc.h(i4).e()) && (TextUtils.isEmpty(v15.owner_address) || (y = c.D(i4).y()) == null || !c.b(v15.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 27), z);
                                if (q0bVar8.Z2 == null) {
                                    HashMap hashMap2 = tx7.a;
                                    if (v14 != null && TextUtils.isEmpty(v14.owner_address) && v14.offer_min_stars > 0 && v14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 28), z2);
                                        v1 = q0bVar8.v1();
                                        if (v1 == null && v1.theme_available) {
                                            long n2 = uh3.n(v1.owner_id);
                                            tL_starGiftUnique = v14;
                                            long n3 = uh3.n(v1.host_id);
                                            if ((n2 > j && q0b.B1(q0bVar8.a, n2)) || (n3 > j && q0b.B1(q0bVar8.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, pf6.M0(2131749359, null), new bxa(q0bVar8, (byte) 29), z3);
                                                boolean z10 = q0bVar8.W2 != null && q0bVar8.v2 && q0bVar8.w2 != null && q0b.A1(q0bVar8.a, q0bVar8.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = q0bVar8.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, pf6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new bxa(q0bVar8, (byte) 12), z10);
                                                if (q0bVar8.W2 == null) {
                                                    if (q0bVar8.p1() != null) {
                                                        t87 t87Var = q0bVar8.y2;
                                                        if (t87Var != null && (message = t87Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z6 = q0b.B1(q0bVar8.a, uh3.n(tL_starGiftUnique3.owner_id));
                                                                        if (z6 && !gy7.n(tL_starGiftUnique)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                                                                            if (q0bVar8.W2 == null) {
                                                                                if (q0bVar8.Z2 == null) {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                    if (!q0bVar8.s2(tL_starGiftUnique2)) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                }
                                                                                z5 = false;
                                                                                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                                                                                I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                                                                                I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                                                                                I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                                                                                I.t = false;
                                                                                I.j0 = true;
                                                                                I.s = (short) 0;
                                                                                I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                                                                                q0bVar8.w0(view, I, false);
                                                                                break;
                                                                            } else {
                                                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                                            }
                                                                            z5 = true;
                                                                            I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                                                                            I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                                                                            I.t = false;
                                                                            I.j0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                                                                            q0bVar8.w0(view, I, false);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = q0bVar8.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z6 = q0b.B1(q0bVar8.a, uh3.n(tL_starGiftUnique3.owner_id));
                                                                if (z6) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                                                                    if (q0bVar8.W2 == null) {
                                                                    }
                                                                    z5 = true;
                                                                    I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                                                                    I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                                                                    I.t = false;
                                                                    I.j0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                                                                    q0bVar8.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique3 = q0bVar8.A2;
                                                        break;
                                                    }
                                                    z6 = false;
                                                    if (z6) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                                                if (q0bVar8.W2 == null) {
                                                }
                                                z5 = true;
                                                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                                                I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                                                I.t = false;
                                                I.j0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                                                q0bVar8.w0(view, I, false);
                                            }
                                        } else {
                                            tL_starGiftUnique = v14;
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, pf6.M0(2131749359, null), new bxa(q0bVar8, (byte) 29), z3);
                                        if (q0bVar8.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = q0bVar8.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, pf6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new bxa(q0bVar8, (byte) 12), z10);
                                        if (q0bVar8.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                                        if (q0bVar8.W2 == null) {
                                        }
                                        z5 = true;
                                        I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                                        I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                                        I.t = false;
                                        I.j0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                                        q0bVar8.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 28), z2);
                                v1 = q0bVar8.v1();
                                if (v1 == null) {
                                }
                                tL_starGiftUnique = v14;
                                z3 = false;
                                I.l(R.drawable.msg_colors, pf6.M0(2131749359, null), new bxa(q0bVar8, (byte) 29), z3);
                                if (q0bVar8.W2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift222 = q0bVar8.w2;
                                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, pf6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new bxa(q0bVar8, (byte) 12), z10);
                                if (q0bVar8.W2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                                if (q0bVar8.W2 == null) {
                                }
                                z5 = true;
                                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                                I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                                I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                                I.t = false;
                                I.j0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                                q0bVar8.w0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 27), z);
                        if (q0bVar8.Z2 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 28), z2);
                        v1 = q0bVar8.v1();
                        if (v1 == null) {
                        }
                        tL_starGiftUnique = v14;
                        z3 = false;
                        I.l(R.drawable.msg_colors, pf6.M0(2131749359, null), new bxa(q0bVar8, (byte) 29), z3);
                        if (q0bVar8.W2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift2222 = q0bVar8.w2;
                        I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, pf6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new bxa(q0bVar8, (byte) 12), z10);
                        if (q0bVar8.W2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                        if (q0bVar8.W2 == null) {
                        }
                        z5 = true;
                        I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                        I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                        I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                        q0bVar8.w0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 27), z);
                if (q0bVar8.Z2 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, pf6.M0(2131749624, null), new bxa(q0bVar8, (byte) 28), z2);
                v1 = q0bVar8.v1();
                if (v1 == null) {
                }
                tL_starGiftUnique = v14;
                z3 = false;
                I.l(R.drawable.msg_colors, pf6.M0(2131749359, null), new bxa(q0bVar8, (byte) 29), z3);
                if (q0bVar8.W2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift22222 = q0bVar8.w2;
                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, pf6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new bxa(q0bVar8, (byte) 12), z10);
                if (q0bVar8.W2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new mya(q0bVar8, objArr2 == true ? 1 : 0), z4);
                if (q0bVar8.W2 == null) {
                }
                z5 = true;
                I.l(R.drawable.menu_transfer, pf6.M0(2131749856, null), new bxa(q0bVar8, (byte) 18), z5);
                I.l(R.drawable.menu_feature_paid, pf6.M0(2131749478, null), new bxa(q0bVar8, (byte) 19), (q0bVar8.c1() || gy7.n(tL_starGiftUnique2)) ? false : true);
                I.l(R.drawable.menu_edit_price, pf6.M0(2131750215, null), new bxa(q0bVar8, (byte) 20), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_delete, pf6.M0(2131750385, null), new bxa(q0bVar8, (byte) 21), !q0bVar8.c1() && gy7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_view_file, pf6.M0(2131749784, null), new bxa(q0bVar8, (byte) 22), (q0bVar8.w2 == null || q0bVar8.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new bxa(q0bVar8, (byte) 23), pf6.M0(2131750169, null), q0bVar8.b1(), true);
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + q0bVar8.s0, -ol.M(2.0f));
                q0bVar8.w0(view, I, false);
                break;
            case 23:
                this.b.O1(true);
                break;
            case 24:
                q0b q0bVar9 = this.b;
                if (!q0bVar9.r2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (q0bVar9.W2 != null || !q0bVar9.s2(q0bVar9.v1())) {
                            q0bVar9.V1();
                            break;
                        } else {
                            q0bVar9.a2();
                            break;
                        }
                    } else {
                        q0bVar9.d1();
                        break;
                    }
                }
                break;
            case 25:
                this.b.N1();
                break;
            case 26:
                this.b.I1();
                break;
            case 27:
                q0b q0bVar10 = this.b;
                TL_stars.TL_starGiftUnique v16 = q0bVar10.v1();
                if (gy7.y(v16)) {
                    if (!q0bVar10.c1()) {
                        gy7.t(q0bVar10.getContext(), q0bVar10.a, q0bVar10.H0, q0bVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!gy7.n(v16)) {
                        q0bVar10.R1();
                        break;
                    } else {
                        q0bVar10.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    q0bVar10.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = q0bVar10.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q0bVar10.H0, q0bVar10.getContext());
                            alertDialog$Builder.a.S = pf6.a0(null, null, 2131749824, q0bVar10.n1());
                            alertDialog$Builder.a.U = pf6.M0(2131749825, null);
                            alertDialog$Builder.j(pf6.M0(2131750385, null), new nya(q0bVar10, v17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), new dx9((byte) 26));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            t87 t87Var2 = q0bVar10.y2;
                            if (t87Var2 != null && (message3 = t87Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(q0bVar10.a).getCurrentTime()) {
                                        f5b.j1(q0bVar10.getContext(), q0bVar10.a, null, new oya(q0bVar10, v17, objArr3 == true ? 1 : 0), q0bVar10.H0);
                                        break;
                                    } else {
                                        Context context = q0bVar10.getContext();
                                        t87 t87Var3 = q0bVar10.y2;
                                        if (t87Var3 != null && (message2 = t87Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                q0bVar10.q2(i2 - ConnectionsManager.getInstance(q0bVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = q0bVar10.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        q0bVar10.q2(i2 - ConnectionsManager.getInstance(q0bVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = q0bVar10.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(q0bVar10.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 28:
                this.b.L1();
                break;
            default:
                this.b.Y1();
                break;
        }
    }
}
