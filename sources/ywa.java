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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    public /* synthetic */ ywa(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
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
                b0b b0bVar = this.b.G2;
                b0bVar.h.e();
                b0bVar.i.e();
                b0bVar.j.e();
                b0bVar.k.e();
                break;
            case 3:
                this.b.M1();
                break;
            case 4:
                p0b p0bVar = this.b;
                hwc hwcVar = p0bVar.Y2;
                if (hwcVar != null) {
                    p0bVar.dismiss();
                    ol.e3(new eoa((Object) hwcVar, (byte) 7), 250L);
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
                p0b p0bVar2 = this.b;
                if (p0bVar2.v1() != null && p0bVar2.v1().host_id != null) {
                    p0bVar2.N1();
                    break;
                } else {
                    wt2.v(null, 2131749770, p0bVar2.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                p0b p0bVar3 = this.b;
                p0bVar3.P2 = true;
                p0bVar3.v2(false);
                break;
            case 9:
                p0b p0bVar4 = this.b;
                p0bVar4.P2 = true;
                p0bVar4.v2(false);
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
                p0b p0bVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    a61 a61Var = p0bVar5.b2;
                    a61Var.i(of6.M0(2131749725, null), true, true);
                    a61Var.g(null, true);
                    a61Var.setOnClickListener(new rya(p0bVar5, (byte) 2));
                    p0bVar5.W1.i(3, of6.M0(2131749717, null), of6.M0(2131749718, null), null);
                    p0bVar5.u2(3, true, null);
                    break;
                }
                break;
            case 20:
                p0b p0bVar6 = this.b;
                if (!p0bVar6.b2.R) {
                    p0bVar6.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final p0b p0bVar7 = this.b;
                final TL_stars.TL_starGiftUnique v13 = p0bVar7.v1();
                if (v13 != null && !TextUtils.isEmpty(v13.slug)) {
                    final boolean z7 = v13.host_id == null;
                    if (p0bVar7.q3 == null) {
                        p0bVar7.q3 = Boolean.valueOf(!z7);
                    }
                    p0bVar7.l2(v13, z7);
                    final int i3 = p0bVar7.p3 + 1;
                    p0bVar7.p3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? yg7.s1(p0bVar7.a).j1(xgc.h(p0bVar7.a).e()) : null;
                    displaystargift.slug = v13.slug;
                    ConnectionsManager.getInstance(p0bVar7.a).sendRequestTyped(displaystargift, new pc(objArr == true ? 1 : 0), new iic() { // from class: exa
                        @Override // iic
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            p0b p0bVar8 = p0b.this;
                            if (z8) {
                                p0bVar8.q3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i3 != p0bVar8.p3) {
                                return;
                            }
                            p0bVar8.l2(v13, p0bVar8.q3.booleanValue());
                            p0bVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                p0b p0bVar8 = this.b;
                String q1 = p0bVar8.q1();
                TL_stars.TL_starGiftUnique v14 = p0bVar8.v1();
                p0bVar8.P1.getLocationInWindow(new int[2]);
                by5 I = by5.I(p0bVar8.P1, p0bVar8.H0, view);
                boolean z8 = (p0bVar8.v1() == null || !p0b.B1(p0bVar8.a, uh3.n(p0bVar8.v1().owner_id)) || !(p0bVar8.x2 instanceof s2b) || p0bVar8.w2 == null || p0bVar8.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = p0bVar8.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, of6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new axa(p0bVar8, (byte) 17), z8);
                I.l(R.drawable.outline_craft, of6.M0(2131749739, null), new axa(p0bVar8, (byte) 24), p0bVar8.a1());
                I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 25), (p0bVar8.v1() == null || !p0b.B1(p0bVar8.a, uh3.n(p0bVar8.v1().owner_id)) || p0bVar8.v1().resell_amount == null || fy7.y(p0bVar8.v1())) ? false : true);
                I.l(R.drawable.msg_link, of6.M0(2131751719, null), new kxa(p0bVar8, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, of6.M0(2131745174, null), new axa(p0bVar8, b), q1 != null);
                if (p0bVar8.Z2 == null) {
                    int i4 = p0bVar8.a;
                    TL_stars.TL_starGiftUnique v15 = p0bVar8.v1();
                    boolean z9 = (p0bVar8.W2 == null && !p0bVar8.z1(p0bVar8.v1()) && ((v12 = p0bVar8.v1()) == null || (peer = v12.host_id) == null || uh3.n(peer) != xgc.h(p0bVar8.a).e())) ? false : true;
                    HashMap hashMap = sx7.a;
                    if (v15 != null && !TextUtils.isEmpty(v15.gift_address) && !TextUtils.isEmpty(v15.owner_address) && !TextUtils.isEmpty(v15.slug) && !z9) {
                        j = 0;
                        if (v15.offer_min_amount > 0 && (((arrayList = v15.resell_amount) == null || arrayList.isEmpty()) && yg7.s1(i4).l4.w0.f)) {
                            long n = uh3.n(v15.owner_id);
                            if ((n == 0 || n != xgc.h(i4).e()) && (TextUtils.isEmpty(v15.owner_address) || (y = c.D(i4).y()) == null || !c.b(v15.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 27), z);
                                if (p0bVar8.Z2 == null) {
                                    HashMap hashMap2 = sx7.a;
                                    if (v14 != null && TextUtils.isEmpty(v14.owner_address) && v14.offer_min_stars > 0 && v14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 28), z2);
                                        v1 = p0bVar8.v1();
                                        if (v1 == null && v1.theme_available) {
                                            long n2 = uh3.n(v1.owner_id);
                                            tL_starGiftUnique = v14;
                                            long n3 = uh3.n(v1.host_id);
                                            if ((n2 > j && p0b.B1(p0bVar8.a, n2)) || (n3 > j && p0b.B1(p0bVar8.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, of6.M0(2131749359, null), new axa(p0bVar8, (byte) 29), z3);
                                                boolean z10 = p0bVar8.W2 != null && p0bVar8.v2 && p0bVar8.w2 != null && p0b.A1(p0bVar8.a, p0bVar8.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = p0bVar8.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, of6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new axa(p0bVar8, (byte) 12), z10);
                                                if (p0bVar8.W2 == null) {
                                                    if (p0bVar8.p1() != null) {
                                                        s87 s87Var = p0bVar8.y2;
                                                        if (s87Var != null && (message = s87Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z6 = p0b.B1(p0bVar8.a, uh3.n(tL_starGiftUnique3.owner_id));
                                                                        if (z6 && !fy7.n(tL_starGiftUnique)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                                                                            if (p0bVar8.W2 == null) {
                                                                                if (p0bVar8.Z2 == null) {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                    if (!p0bVar8.s2(tL_starGiftUnique2)) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                }
                                                                                z5 = false;
                                                                                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                                                                                I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                                                                                I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                                                                                I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                                                                                I.t = false;
                                                                                I.j0 = true;
                                                                                I.s = (short) 0;
                                                                                I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                                                                                p0bVar8.w0(view, I, false);
                                                                                break;
                                                                            } else {
                                                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                                            }
                                                                            z5 = true;
                                                                            I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                                                                            I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                                                                            I.t = false;
                                                                            I.j0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                                                                            p0bVar8.w0(view, I, false);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = p0bVar8.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z6 = p0b.B1(p0bVar8.a, uh3.n(tL_starGiftUnique3.owner_id));
                                                                if (z6) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                                                                    if (p0bVar8.W2 == null) {
                                                                    }
                                                                    z5 = true;
                                                                    I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                                                                    I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                                                                    I.t = false;
                                                                    I.j0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                                                                    p0bVar8.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique3 = p0bVar8.A2;
                                                        break;
                                                    }
                                                    z6 = false;
                                                    if (z6) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                                                if (p0bVar8.W2 == null) {
                                                }
                                                z5 = true;
                                                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                                                I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                                                I.t = false;
                                                I.j0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                                                p0bVar8.w0(view, I, false);
                                            }
                                        } else {
                                            tL_starGiftUnique = v14;
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, of6.M0(2131749359, null), new axa(p0bVar8, (byte) 29), z3);
                                        if (p0bVar8.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = p0bVar8.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, of6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new axa(p0bVar8, (byte) 12), z10);
                                        if (p0bVar8.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                                        if (p0bVar8.W2 == null) {
                                        }
                                        z5 = true;
                                        I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                                        I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                                        I.t = false;
                                        I.j0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                                        p0bVar8.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 28), z2);
                                v1 = p0bVar8.v1();
                                if (v1 == null) {
                                }
                                tL_starGiftUnique = v14;
                                z3 = false;
                                I.l(R.drawable.msg_colors, of6.M0(2131749359, null), new axa(p0bVar8, (byte) 29), z3);
                                if (p0bVar8.W2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift222 = p0bVar8.w2;
                                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, of6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new axa(p0bVar8, (byte) 12), z10);
                                if (p0bVar8.W2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                                if (p0bVar8.W2 == null) {
                                }
                                z5 = true;
                                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                                I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                                I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                                I.t = false;
                                I.j0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                                p0bVar8.w0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 27), z);
                        if (p0bVar8.Z2 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 28), z2);
                        v1 = p0bVar8.v1();
                        if (v1 == null) {
                        }
                        tL_starGiftUnique = v14;
                        z3 = false;
                        I.l(R.drawable.msg_colors, of6.M0(2131749359, null), new axa(p0bVar8, (byte) 29), z3);
                        if (p0bVar8.W2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift2222 = p0bVar8.w2;
                        I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, of6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new axa(p0bVar8, (byte) 12), z10);
                        if (p0bVar8.W2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                        if (p0bVar8.W2 == null) {
                        }
                        z5 = true;
                        I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                        I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                        I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                        p0bVar8.w0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 27), z);
                if (p0bVar8.Z2 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, of6.M0(2131749624, null), new axa(p0bVar8, (byte) 28), z2);
                v1 = p0bVar8.v1();
                if (v1 == null) {
                }
                tL_starGiftUnique = v14;
                z3 = false;
                I.l(R.drawable.msg_colors, of6.M0(2131749359, null), new axa(p0bVar8, (byte) 29), z3);
                if (p0bVar8.W2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift22222 = p0bVar8.w2;
                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, of6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new axa(p0bVar8, (byte) 12), z10);
                if (p0bVar8.W2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new lya(p0bVar8, objArr2 == true ? 1 : 0), z4);
                if (p0bVar8.W2 == null) {
                }
                z5 = true;
                I.l(R.drawable.menu_transfer, of6.M0(2131749856, null), new axa(p0bVar8, (byte) 18), z5);
                I.l(R.drawable.menu_feature_paid, of6.M0(2131749478, null), new axa(p0bVar8, (byte) 19), (p0bVar8.c1() || fy7.n(tL_starGiftUnique2)) ? false : true);
                I.l(R.drawable.menu_edit_price, of6.M0(2131750215, null), new axa(p0bVar8, (byte) 20), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_delete, of6.M0(2131750385, null), new axa(p0bVar8, (byte) 21), !p0bVar8.c1() && fy7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_view_file, of6.M0(2131749784, null), new axa(p0bVar8, (byte) 22), (p0bVar8.w2 == null || p0bVar8.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new axa(p0bVar8, (byte) 23), of6.M0(2131750169, null), p0bVar8.b1(), true);
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + p0bVar8.s0, -ol.M(2.0f));
                p0bVar8.w0(view, I, false);
                break;
            case 23:
                this.b.O1(true);
                break;
            case 24:
                p0b p0bVar9 = this.b;
                if (!p0bVar9.r2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (p0bVar9.W2 != null || !p0bVar9.s2(p0bVar9.v1())) {
                            p0bVar9.V1();
                            break;
                        } else {
                            p0bVar9.a2();
                            break;
                        }
                    } else {
                        p0bVar9.d1();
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
                p0b p0bVar10 = this.b;
                TL_stars.TL_starGiftUnique v16 = p0bVar10.v1();
                if (fy7.y(v16)) {
                    if (!p0bVar10.c1()) {
                        fy7.t(p0bVar10.getContext(), p0bVar10.a, p0bVar10.H0, p0bVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!fy7.n(v16)) {
                        p0bVar10.R1();
                        break;
                    } else {
                        p0bVar10.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    p0bVar10.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = p0bVar10.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p0bVar10.H0, p0bVar10.getContext());
                            alertDialog$Builder.a.S = of6.a0(null, null, 2131749824, p0bVar10.n1());
                            alertDialog$Builder.a.U = of6.M0(2131749825, null);
                            alertDialog$Builder.j(of6.M0(2131750385, null), new mya(p0bVar10, v17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(of6.M0(2131752562, null), new cx9((byte) 26));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            s87 s87Var2 = p0bVar10.y2;
                            if (s87Var2 != null && (message3 = s87Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(p0bVar10.a).getCurrentTime()) {
                                        e5b.j1(p0bVar10.getContext(), p0bVar10.a, null, new nya(p0bVar10, v17, objArr3 == true ? 1 : 0), p0bVar10.H0);
                                        break;
                                    } else {
                                        Context context = p0bVar10.getContext();
                                        s87 s87Var3 = p0bVar10.y2;
                                        if (s87Var3 != null && (message2 = s87Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                p0bVar10.q2(i2 - ConnectionsManager.getInstance(p0bVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = p0bVar10.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        p0bVar10.q2(i2 - ConnectionsManager.getInstance(p0bVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = p0bVar10.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(p0bVar10.a).getCurrentTime()) {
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
