// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf7 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yf7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x046b, code lost:
    
        if (r0 <= 0) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03b3  */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<tub> arrayList;
        int i2;
        TLRPC.EmojiStatus emojiStatus;
        long j;
        int i3;
        z1b z1bVar;
        z1b z1bVar2;
        z1b z1bVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj4;
                lq2 lq2Var = (lq2) obj3;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (ezcVar != null) {
                    ArrayList<zsc> arrayList2 = ezcVar.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            zsc zscVar = arrayList2.get(i5);
                            i5++;
                            zsc zscVar2 = zscVar;
                            if (zscVar2 instanceof gwc) {
                                ibc ibcVar = ((gwc) zscVar2).message.action;
                                if (ibcVar instanceof ddc) {
                                    i = 2;
                                } else if (ibcVar instanceof edc) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    gj7Var.f4(ezcVar, false);
                    nm.h3(new kg4(gj7Var, lq2Var, i, b2));
                    break;
                } else if (lq2Var != null) {
                    nm.h3(new d77(lq2Var, tL_error, (byte) 25));
                    break;
                }
                break;
            case 1:
                gj7 gj7Var2 = (gj7) obj4;
                mg2 mg2Var = (mg2) obj3;
                uad uadVar = (uad) obj;
                if (uadVar != null) {
                    gj7Var2.j4(uadVar.chats, false);
                    arrayList = uadVar.chats;
                    gj7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                mg2Var.a(arrayList);
                break;
            case 2:
                gj7 gj7Var3 = (gj7) obj4;
                yq2 yq2Var = (yq2) obj3;
                b7d b7dVar = (b7d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (b7dVar != null) {
                    gj7Var3.j4(b7dVar.chats, false);
                    gj7Var3.q4(b7dVar.users, false);
                    ArrayList<nxb> arrayList3 = b7dVar.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        nxb nxbVar = arrayList3.get(i6);
                        i6++;
                        long j2 = -fj3.n(nxbVar.peer);
                        if (gj7Var3.P0(j2) == null) {
                            gj7Var3.j3(0, j2, true);
                        }
                    }
                    yq2Var.a(b7dVar, null);
                    break;
                } else {
                    yq2Var.a(null, tL_error2);
                    break;
                }
            case 3:
                gj7 gj7Var4 = (gj7) obj4;
                ph3 ph3Var = (ph3) obj3;
                a7d a7dVar = (a7d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (a7dVar != null) {
                    gj7Var4.j4(a7dVar.chats, false);
                    gj7Var4.q4(a7dVar.users, false);
                    ArrayList<Long> arrayList4 = a7dVar.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (gj7Var4.P0(longValue) == null) {
                            gj7Var4.j3(0, longValue, true);
                        }
                    }
                }
                ph3Var.a(a7dVar, tL_error3);
                break;
            case 4:
                ut7 ut7Var = (ut7) obj4;
                rs7 rs7Var = (rs7) obj3;
                wdd wddVar = (wdd) obj;
                int i8 = ut7Var.a;
                ut7Var.g = false;
                if (!(wddVar instanceof xdd) || wddVar.messages.isEmpty()) {
                    ut7Var.h = true;
                    break;
                } else {
                    gj7.w1(i8).q4(wddVar.users, false);
                    gj7.w1(i8).j4(wddVar.chats, false);
                    if (TLObject.hasFlag(wddVar.flags, 1) && (i2 = wddVar.posts_between) > 0) {
                        b2 = i2;
                    }
                    ut7Var.f = b2;
                    if (!ut7Var.i) {
                        ut7Var.i = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(wddVar.flags, 8)) {
                            i9 = wddVar.first_after_posts;
                        }
                        ut7Var.e = Math.max(1, i9);
                    }
                    ArrayList<bpc> arrayList5 = wddVar.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        bpc bpcVar = arrayList5.get(i4);
                        i4++;
                        bpc bpcVar2 = bpcVar;
                        if (bpcVar2 != null) {
                            ut7Var.c.add(new tt7(bpcVar2));
                        }
                    }
                    rs7Var.run();
                    break;
                }
                break;
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((dz0) obj3).dismiss();
                break;
            case 6:
                uz7 uz7Var = (uz7) obj4;
                e eVar = (e) obj3;
                ezc ezcVar2 = (ezc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (ezcVar2 != null) {
                    gj7.w1(uz7Var.c).f4(ezcVar2, false);
                }
                if (tL_error4 != null) {
                    nm.h3(new wu7(eVar, tL_error4, (byte) 11));
                    break;
                }
                break;
            case 7:
                y58 y58Var = (y58) obj4;
                n74 n74Var = (n74) obj3;
                ((pk6) n74Var).r(y58Var.l1, (TLRPC.MessageMedia) obj, (uac) obj2);
                y58Var.U(n74Var);
                break;
            case 8:
                w7f w7fVar = (w7f) obj3;
                uhc uhcVar = (uhc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((ze) obj4).dismiss();
                if (tL_error5 != null) {
                    w7fVar.a(null, tL_error5.text);
                    break;
                } else {
                    w7fVar.a(uhcVar, null);
                    break;
                }
            case 9:
                ((d21) obj4).b();
                ((qb8) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                mt8 mt8Var = (mt8) obj3;
                Long l2 = (Long) obj;
                Integer num = (Integer) obj2;
                premiumPreviewFragment.getClass();
                if (l2 == null) {
                    emojiStatus = new TLRPC.TL_emojiStatusEmpty();
                } else {
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    tL_emojiStatus.document_id = l2.longValue();
                    if (num != null) {
                        tL_emojiStatus.flags |= 1;
                        tL_emojiStatus.until = num.intValue();
                    }
                    emojiStatus = tL_emojiStatus;
                }
                premiumPreviewFragment.getMessagesController().C5(emojiStatus, null);
                mt8Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                s29 s29Var = (s29) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((f5b) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    dmc dmcVar = (dmc) obj5;
                    if (dmcVar.pinned_to_top) {
                        int i11 = yb8.b;
                        d3f M = d3f.M(yb8.class);
                        M.H = dmcVar;
                        M.N(s29Var.k1 == dmcVar.gift.id);
                        M.v = 1;
                        arrayList6.add(M);
                    }
                }
                break;
            case 12:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(ki6.V(null, null, 2131742514, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                nz5 nz5Var = (nz5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                nm.r((mda) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                nz5Var.a(Long.valueOf(j));
                break;
            case 14:
                b2b b2bVar = (b2b) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                z1b[] z1bVarArr = b2bVar.n;
                ym5 ym5Var = b2bVar.a0;
                if (ym5Var != null) {
                    ym5Var.f(true);
                    b2bVar.a0 = null;
                }
                b2bVar.n0 = true;
                b2bVar.o0 = starGift == null;
                b2bVar.p0 = runnable;
                u1b u1bVar = new u1b(b2bVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < z1bVarArr.length; i12++) {
                    z1b z1bVar4 = z1bVarArr[i12];
                    if (z1bVar4 != null) {
                        TL_stars.StarGift starGift2 = z1bVar4.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList9.add(Integer.valueOf(i12));
                        }
                    }
                }
                int i13 = 4;
                int i14 = 40;
                if (arrayList9.size() == 1) {
                    u1bVar.e(z1bVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    u1bVar.d(false);
                    u1bVar.c(26.0f, -26.0f);
                    u1bVar.a(90);
                    u1bVar.d(true);
                    u1bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    z1b z1bVar5 = z1bVarArr[0];
                    if (z1bVar5 != null) {
                        TL_stars.StarGift starGift3 = z1bVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            u1bVar.e(z1bVar5, iArr[0], 0.0f);
                            u1bVar.c(25.0f, -22.0f);
                            i3 = 1;
                            z1bVar = z1bVarArr[1];
                            if (z1bVar != null) {
                                TL_stars.StarGift starGift4 = z1bVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i3 > 0) {
                                        u1bVar.a(42);
                                    }
                                    u1bVar.e(z1bVarArr[1], iArr[i3], 0.0f);
                                    u1bVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            z1bVar2 = z1bVarArr[2];
                            if (z1bVar2 != null) {
                                TL_stars.StarGift starGift5 = z1bVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i3 > 0) {
                                        u1bVar.a(42);
                                    }
                                    u1bVar.e(z1bVarArr[2], iArr[i3], 180.0f);
                                    u1bVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            z1bVar3 = z1bVarArr[3];
                            if (z1bVar3 != null) {
                                TL_stars.StarGift starGift6 = z1bVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i3 > 0) {
                                        u1bVar.a(42);
                                    }
                                    u1bVar.e(z1bVarArr[3], iArr[i3], 0.0f);
                                    u1bVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            u1bVar.d(false);
                            u1bVar.a(40);
                            u1bVar.d(true);
                            u1bVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    z1bVar = z1bVarArr[1];
                    if (z1bVar != null) {
                    }
                    z1bVar2 = z1bVarArr[2];
                    if (z1bVar2 != null) {
                    }
                    z1bVar3 = z1bVarArr[3];
                    if (z1bVar3 != null) {
                    }
                    u1bVar.d(false);
                    u1bVar.a(40);
                    u1bVar.d(true);
                    u1bVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                t1b t1bVar = new t1b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new wz8((Object) b2bVar, i13, (Object) starGift, (byte) 17));
                ArrayList arrayList10 = u1bVar.b;
                arrayList10.add(t1bVar);
                arrayList10.add(new t1b(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                u1bVar.d = new k0b((Object) b2bVar, (Object) starGift, (Object) arrayList8, (Object) runnable, (byte) 3);
                u1bVar.e = false;
                u1bVar.c = 0;
                u1bVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    v1b v1bVar = u1bVar.a;
                    if (i4 >= size6) {
                        v1bVar.L = u1bVar;
                        u1bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        t1b t1bVar2 = (t1b) obj6;
                        int i16 = t1bVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = t1bVar2.f;
                            if (f != 0.0f) {
                                v1bVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((s7b) obj4).Y0((d3f) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                h7b h7bVar = (h7b) obj4;
                d3f d3fVar = (d3f) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (h7bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new u41((FrameLayout) h7bVar.b, h7bVar.K0).I(R.raw.stars_topup, ki6.M0(2131744612, null), nm.X2(ki6.G((int) d3fVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        h7bVar.U1.c(true);
                        o5b.v(h7bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new u41((FrameLayout) h7bVar.b, h7bVar.K0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                i7b i7bVar = (i7b) obj4;
                d3f d3fVar2 = (d3f) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (i7bVar.getContext() != null) {
                    i7bVar.dismiss();
                    o5b.v(i7bVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            u41.b0(T).I(R.raw.stars_topup, ki6.M0(2131744612, null), nm.X2(ki6.G((int) d3fVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            u41.b0(T).Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                yye yyeVar = (yye) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                am8 am8Var = yyeVar.x1;
                xye xyeVar = yyeVar.G1;
                yyeVar.k1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        yyeVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = yye.I0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        xa7.b(valueOf, I0.entities, false, true, false, false, 0);
                        yyeVar.y1.setText(yyeVar.J0(valueOf));
                        xyeVar.D(am8Var);
                        break;
                    } else if (yyeVar.N1) {
                        yyeVar.dismiss();
                        yv7.e().k(yv7.Y4, 1, ki6.M0(2131743395, null));
                        break;
                    } else {
                        emb.w(null, 2131743395, new u41((FrameLayout) yyeVar.b, yyeVar.K0), null);
                        uye uyeVar = yyeVar.v1.e;
                        String str3 = yyeVar.u1;
                        yyeVar.t1 = str3;
                        uyeVar.setText(yye.G0(str3, null, null));
                        xyeVar.D(am8Var);
                        break;
                    }
                } else {
                    yyeVar.Q0();
                    break;
                }
                break;
            case 19:
                a81 a81Var = (a81) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                w3f w3fVar = ((v3f) obj4).i;
                if (!emb.d(hqb.b, (TLEnumObject) obj) || tL_error7 != null) {
                    w3fVar.getClass();
                    z = false;
                }
                a81Var.a(Boolean.valueOf(z));
                w3fVar.getClass();
                break;
            case 20:
                ArrayList arrayList11 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i17 = ((k6f) obj4).a.b;
                if (vector != null) {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    for (int i18 = 0; i18 < vector.objects.size(); i18++) {
                        if (((Long) arrayList11.get(i18)).longValue() > 0) {
                            qzc b22 = gj7.w1(i17).b2((Long) arrayList11.get(i18));
                            if (b22 != null) {
                                llc llcVar = (llc) vector.objects.get(i18);
                                b22.stories_max_id = llcVar;
                                int i19 = b22.flags2;
                                if (llcVar != null) {
                                    b22.flags2 = i19 | 32;
                                } else {
                                    b22.flags2 = i19 & (-33);
                                }
                                arrayList12.add(b22);
                            }
                        } else {
                            tub O0 = gj7.w1(i17).O0((Long) arrayList11.get(i18));
                            if (O0 != null) {
                                llc llcVar2 = (llc) vector.objects.get(i18);
                                O0.stories_max_id = llcVar2;
                                int i20 = O0.flags2;
                                if (llcVar2 != null) {
                                    O0.flags2 = i20 | 16;
                                } else {
                                    O0.flags2 = i20 & (-17);
                                }
                                arrayList13.add(O0);
                            }
                        }
                    }
                    xl7.b0(i17).r1(arrayList12, arrayList13, true, true);
                    yv7.f(i17).k(2, 0);
                    break;
                }
                break;
            case 21:
                ((sqf) obj4).o0((d8f) obj3, (oa5) obj, (String) obj2);
                break;
            case 22:
                wrf wrfVar = (wrf) obj4;
                bg7 bg7Var = (bg7) obj3;
                d2d d2dVar = (d2d) obj;
                if (((String) obj2) != null) {
                    wrfVar.d0.setLoading(false);
                    break;
                } else {
                    bg7Var.a(d2dVar != null ? d2dVar.address : null);
                    break;
                }
            default:
                pvf pvfVar = (pvf) obj4;
                String str4 = (String) obj3;
                led ledVar = (led) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i21 = pvfVar.a;
                if (ledVar != null) {
                    gj7.w1(i21).q4(ledVar.users, false);
                    gj7.w1(i21).j4(ledVar.chats, false);
                    TLRPC.MessageMedia messageMedia = ledVar.media;
                    if (messageMedia != null) {
                        r13 = messageMedia.webpage;
                    }
                }
                pvfVar.b.put(str4, r13);
                ArrayList arrayList14 = (ArrayList) pvfVar.c.remove(str4);
                if (arrayList14 != null) {
                    int size7 = arrayList14.size();
                    while (i4 < size7) {
                        Object obj7 = arrayList14.get(i4);
                        i4++;
                        ((w7f) obj7).a(r13, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
