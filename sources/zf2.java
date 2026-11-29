// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf2 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rfc
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        ncc nccVar;
        ncc nccVar2;
        byte b = this.a;
        String str = "";
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gg2 gg2Var = (gg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        gg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new j04(gg2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    break;
                }
                break;
            case 1:
                w7 w7Var = (w7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = w7Var.G;
                w7Var.a0 = false;
                w7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                w7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = w7Var.n;
                if (matrix == null) {
                    w7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                w7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = w7Var.n;
                int[] iArr = w7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                w7Var.h.setLocalMatrix(w7Var.n);
                paint.setShader(w7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                hm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                break;
            case 2:
                ie ieVar = (ie) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (ieVar.G0 == null) {
                        ieVar.G0 = new Paint(1);
                    }
                    ieVar.D0 = bitmap2;
                    Bitmap bitmap3 = ieVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    ieVar.F0 = bitmapShader;
                    ieVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    ieVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = ieVar.E0;
                    int[] iArr2 = ieVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    ieVar.F0.setLocalMatrix(ieVar.E0);
                    ieVar.b1.invalidate();
                    break;
                }
                break;
            case 3:
                ((ze) obj2).run();
                break;
            case 4:
                ((sx) obj2).L.p0 = ((Integer) obj).intValue() - hm.n > hm.L(20.0f);
                break;
            case 5:
                HashMap hashMap = ((kn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                s67 s67Var = (s67) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = s67Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
                    TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia;
                    tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                    tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                    tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                    tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                    tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                    tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                    if ((tL_messageMediaGiveawayResults.flags & 32) != 0) {
                        tL_messageMediaGiveaway.flags |= 32;
                        tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                    }
                } else {
                    tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia;
                }
                TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
                long j = s67Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = yn0.b(s67Var);
                    TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-s67Var.Z0()));
                    boolean z = N0 != null && de2.V(N0);
                    c31 c31Var = new c31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        c31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        c31Var.b.setText(nd6.M0(2131753332, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            c31Var.g(R.raw.forward, 30, 30, new String[0]);
                            c31Var.b.setText(nd6.M0(2131753330, null));
                        } else {
                            c31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            c31Var.b.setText(nd6.M0(2131753331, null));
                        }
                    }
                    c31Var.b.setSingleLine(false);
                    c31Var.b.setMaxLines(2);
                    t31 t31Var = new t31(Q.getResourceProvider(), Q.getParentActivity(), true);
                    t31Var.e(nd6.M0(2131748732, null));
                    t31Var.b = new zc7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    c31Var.setButton(t31Var);
                    v31.g(Q, c31Var, 2750).j();
                    break;
                }
                break;
            case 7:
                vp0 vp0Var = (vp0) obj2;
                ArrayList arrayList = vp0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                scc sccVar = vp0Var.a;
                if (sccVar != null && (nccVar = sccVar.g3) != null) {
                    nccVar.O(true);
                    break;
                }
                break;
            case 8:
                ks0 ks0Var = (ks0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = ks0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    ks0Var.i(true);
                }
                hm.d3(new x30(ks0Var, str2, (byte) 16), 120L);
                break;
            case 9:
                mw0 mw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                mw0Var.c(sb.toString());
                break;
            case 10:
                g51 g51Var = (g51) obj2;
                boolean z2 = ((Integer) obj).intValue() > hm.L(20.0f);
                if (g51Var.G != z2) {
                    g51Var.G = z2;
                    if (!z2) {
                        g51Var.a.A0(0);
                        break;
                    }
                }
                break;
            case 11:
                ((rc1) obj2).x(((Integer) obj).intValue());
                break;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                lc1 lc1Var = ((vc1) obj2).f;
                lc1Var.setText(charSequence);
                lc1Var.w(charSequence.length(), charSequence.length());
                break;
            case 13:
                ((hd1) obj2).K(((Long) obj).longValue());
                break;
            case 14:
                hm.c3(new z31((th1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 23));
                break;
            case 15:
                hm.c3(new z31((jk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 29));
                break;
            case 16:
                ((kk9) obj2).a((jn3) obj);
                break;
            case 17:
                ((zqc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((x62) obj2).w;
                chatAttachAlertPhotoLayout.v0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.b.dismiss();
                break;
            case 19:
                hm.d0(((i82) obj2).s, new bn0((byte) 6));
                break;
            case 20:
                yk9 yk9Var = (yk9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = yk9Var.b;
                int i2 = yk9Var.a;
                hl9 hl9Var = yk9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = hl9Var.t3;
                    ArrayList arrayList4 = hl9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        uj9 uj9Var = hl9Var.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
                        }
                        vk9 vk9Var = hl9Var.v3;
                        if (vk9Var != null) {
                            vk9Var.e(false);
                        }
                        ml0 ml0Var = (ml0) arrayList4.get(i2);
                        ml0 ml0Var2 = (ml0) arrayList4.get(i);
                        String R4 = hl9.y3(ml0Var.b) ? hl9Var.R4(ml0Var) : "";
                        CharSequence charSequence2 = str;
                        if (hl9.y3(ml0Var2.b)) {
                            charSequence2 = hl9Var.R4(ml0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(R4.subSequence(0, Math.max(0, Math.min(yk9Var.c, R4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(yk9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        hl9.U2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            cp9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new ml0(pageblockparagraph, ml0Var.c, ml0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                ml0 ml0Var3 = (ml0) arrayList5.get(0);
                                if (hl9.y3(ml0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) cp9.z(ml0Var3.b));
                                    cp9.b(ml0Var3.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    cp9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new ml0(pageblockparagraph2, ml0Var.c, ml0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                ml0 ml0Var4 = (ml0) b10.g(1, arrayList5);
                                if (hl9.y3(ml0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(cp9.z(ml0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    cp9.b(ml0Var4.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    cp9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new ml0(pageblockparagraph3, ml0Var2.c, ml0Var2.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = hl9Var.s3;
                        if (richMessage2 == null) {
                            hl9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                hl9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            hl9Var.y4((ml0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        hl9Var.v4();
                        hl9Var.g3.O(false);
                        uj9 uj9Var2 = hl9Var.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                        }
                        hl9Var.p3.onContentChanged();
                        hl9Var.post(new d29(yk9Var, arrayList5.isEmpty() ? null : (ml0) b10.g(1, arrayList5), (byte) 24));
                        break;
                    }
                }
                break;
            case 21:
                ((u82) obj2).a.r.S1((TL_iv.RichMessage) obj);
                break;
            case 22:
                ((ve2) obj2).e.T = (String) obj;
                break;
            case 23:
                hh2 hh2Var = ((dh2) obj2).d;
                hh2Var.A1 = ((Integer) obj).intValue();
                hm.U3(hh2Var.r0, hh2Var.c);
                break;
            case 24:
                sh2 sh2Var = (sh2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                sh2Var.H = connectedbots;
                TL_account.TL_connectedBot tL_connectedBot = (connectedbots == null || connectedbots.connected_bots.isEmpty()) ? null : sh2Var.H.connected_bots.get(0);
                sh2Var.I = tL_connectedBot;
                sh2Var.N = tL_connectedBot == null ? null : sh2Var.getMessagesController().Y1(Long.valueOf(sh2Var.I.bot_id));
                TL_account.TL_connectedBot tL_connectedBot2 = sh2Var.I;
                sh2Var.K = tL_connectedBot2 != null ? TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights) : TL_account.TL_businessBotRights.makeDefault();
                TL_account.TL_connectedBot tL_connectedBot3 = sh2Var.I;
                sh2Var.J = tL_connectedBot3 != null ? tL_connectedBot3.recipients.exclude_selected : true;
                u51 u51Var = sh2Var.w;
                if (u51Var != null) {
                    u51Var.i(tL_connectedBot3 != null ? tL_connectedBot3.recipients : null);
                }
                scc sccVar2 = sh2Var.c;
                if (sccVar2 != null && (nccVar2 = sccVar2.g3) != null) {
                    nccVar2.O(true);
                }
                sh2Var.a0(true);
                sh2Var.U = true;
                break;
            case 25:
                rm2 rm2Var = (rm2) obj2;
                rm2Var.k0.n.P = ((Float) obj).floatValue();
                qm2 qm2Var = rm2Var.k0;
                pm2 pm2Var = qm2Var.d;
                if (pm2Var != null) {
                    pm2Var.setVolume(qm2Var.n.P);
                    break;
                }
                break;
            case 26:
                wo2 wo2Var = (wo2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = wo2Var.n;
                boolean z3 = arrayList9 == null || arrayList9.isEmpty();
                wo2Var.n = arrayList8;
                scc sccVar3 = wo2Var.f;
                if (sccVar3 != null) {
                    sccVar3.g3.O(z3);
                    break;
                }
                break;
            case 27:
                ((hv2) obj2).c0((TL_account.TL_birthday) obj);
                break;
            default:
                ((xz2) obj2).b1((Pair) obj);
                break;
        }
    }
}
