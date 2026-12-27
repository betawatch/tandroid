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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi2 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ege
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        kce kceVar;
        int[] iArr;
        String str;
        kce kceVar2;
        byte b = this.a;
        String str2 = "";
        boolean z = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ej2 ej2Var = (ej2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        ej2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new a64(ej2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    break;
                }
                break;
            case 1:
                y7 y7Var = (y7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = y7Var.J;
                y7Var.d0 = false;
                y7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                y7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = y7Var.n;
                if (matrix == null) {
                    y7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                y7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = y7Var.n;
                int[] iArr2 = y7Var.r;
                matrix2.postTranslate(-iArr2[0], -iArr2[1]);
                y7Var.h.setLocalMatrix(y7Var.n);
                paint.setShader(y7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                break;
            case 2:
                ((bf) obj2).run();
                break;
            case 3:
                ((qy) obj2).O.s0 = ((Integer) obj).intValue() - an.n > an.M(20.0f);
                break;
            case 4:
                HashMap hashMap = ((gp0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                hh7 hh7Var = (hh7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = hh7Var.k.media;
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
                long j = hh7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b2 = tp0.b(hh7Var);
                    TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(-hh7Var.d1()));
                    boolean z2 = O0 != null && xg2.V(O0);
                    w41 w41Var = new w41(R.getParentActivity(), R.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        w41Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        w41Var.b.setText(oo6.M0(2131753326, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            w41Var.g(R.raw.forward, 30, 30, new String[0]);
                            w41Var.b.setText(oo6.M0(2131753324, null));
                        } else {
                            w41Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            w41Var.b.setText(oo6.M0(2131753325, null));
                        }
                    }
                    w41Var.b.setSingleLine(false);
                    w41Var.b.setMaxLines(2);
                    n51 n51Var = new n51(R.getResourceProvider(), R.getParentActivity(), true);
                    n51Var.e(oo6.M0(2131748649, null));
                    n51Var.b = new un7(payments_giveawayinfo, z2, b2, j, tL_messageMediaGiveaway2, R);
                    w41Var.setButton(n51Var);
                    p51.g(R, w41Var, 2750).j();
                    break;
                }
                break;
            case 6:
                pr0 pr0Var = (pr0) obj2;
                ArrayList arrayList = pr0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                qce qceVar = pr0Var.a;
                if (qceVar != null && (kceVar = qceVar.j3) != null) {
                    kceVar.O(true);
                    break;
                }
                break;
            case 7:
                cu0 cu0Var = (cu0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = cu0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    cu0Var.i(true);
                }
                an.i3(new y20(cu0Var, str3, (byte) 18), 120L);
                break;
            case 8:
                cy0 cy0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                cy0Var.c(sb.toString());
                break;
            case 9:
                z61 z61Var = (z61) obj2;
                boolean z3 = ((Integer) obj).intValue() > an.M(20.0f);
                if (z61Var.J != z3) {
                    z61Var.J = z3;
                    if (!z3) {
                        z61Var.a.E0(0);
                        break;
                    }
                }
                break;
            case 10:
                ((me1) obj2).x(((Integer) obj).intValue());
                break;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                ge1 ge1Var = ((qe1) obj2).f;
                ge1Var.setText(charSequence);
                ge1Var.A(charSequence.length(), charSequence.length());
                break;
            case 12:
                ((cf1) obj2).I0(((Long) obj).longValue());
                break;
            case 13:
                an.h3(new a31((qj1) obj2, (goc) obj, (byte) 25));
                break;
            case 14:
                an.h3(new wk1((im1) obj2, (goc) obj, z ? 1 : 0));
                break;
            case 15:
                d17 d17Var = (d17) obj2;
                vse vseVar = (vse) obj;
                float f = ChatActivityEnterView.s9;
                if (vseVar != null) {
                    str = vseVar.a;
                    iArr = vseVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!d17Var.a) {
                    d17Var.a = true;
                    d17Var.b = str;
                    d17Var.c = iArr;
                    nf5 nf5Var = d17Var.d;
                    d17Var.d = null;
                    if (nf5Var != null) {
                        nf5Var.run();
                        break;
                    }
                }
                break;
            case 16:
                ((ate) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 17:
                ((sse) obj2).a((gs3) obj);
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f92) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                break;
            case 19:
                an.e0(((sa2) obj2).O, new wo0((byte) 6));
                break;
            case 20:
                ly9 ly9Var = (ly9) obj2;
                j6c j6cVar = (j6c) obj;
                int i = ly9Var.b;
                int i2 = ly9Var.a;
                uy9 uy9Var = ly9Var.e;
                if (j6cVar != null) {
                    ArrayList arrayList3 = uy9Var.w3;
                    ArrayList arrayList4 = uy9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        jx9 jx9Var = uy9Var.U3;
                        if (jx9Var != null) {
                            jx9Var.d();
                        }
                        iy9 iy9Var = uy9Var.y3;
                        if (iy9Var != null) {
                            iy9Var.e(false);
                        }
                        jn0 jn0Var = (jn0) arrayList4.get(i2);
                        jn0 jn0Var2 = (jn0) arrayList4.get(i);
                        String Y4 = uy9.F3(jn0Var.b) ? uy9Var.Y4(jn0Var) : "";
                        CharSequence charSequence2 = str2;
                        if (uy9.F3(jn0Var2.b)) {
                            charSequence2 = uy9Var.Y4(jn0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(0, Math.max(0, Math.min(ly9Var.c, Y4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(ly9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        uy9.b3(arrayList5, j6cVar.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            q2a.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new jn0(pageblockparagraph, jn0Var.c, jn0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                jn0 jn0Var3 = (jn0) arrayList5.get(0);
                                if (uy9.F3(jn0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) q2a.z(jn0Var3.b));
                                    q2a.b(jn0Var3.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    q2a.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new jn0(pageblockparagraph2, jn0Var.c, jn0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                jn0 jn0Var4 = (jn0) w50.g(1, arrayList5);
                                if (uy9.F3(jn0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(q2a.z(jn0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    q2a.b(jn0Var4.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    q2a.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new jn0(pageblockparagraph3, jn0Var2.c, jn0Var2.d));
                                }
                            }
                        }
                        j6c j6cVar2 = uy9Var.v3;
                        if (j6cVar2 == null) {
                            uy9Var.v3 = j6cVar;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = j6cVar.photos;
                            if (arrayList6 != null) {
                                j6cVar2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = j6cVar.documents;
                            if (arrayList7 != null) {
                                uy9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            uy9Var.F4((jn0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        uy9Var.C4();
                        uy9Var.j3.O(false);
                        jx9 jx9Var2 = uy9Var.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.h();
                        }
                        uy9Var.s3.onContentChanged();
                        uy9Var.post(new eg9(ly9Var, arrayList5.isEmpty() ? null : (jn0) w50.g(1, arrayList5), (byte) 29));
                        break;
                    }
                }
                break;
            case 21:
                ((hb2) ((vv6) obj2).a).N.Z1((j6c) obj);
                break;
            case 22:
                ((sh2) obj2).e.W = (String) obj;
                break;
            case 23:
                gk2 gk2Var = ((ck2) obj2).d;
                gk2Var.D1 = ((Integer) obj).intValue();
                an.Z3(gk2Var.u0, gk2Var.c);
                break;
            case 24:
                tk2 tk2Var = (tk2) obj2;
                rfc rfcVar = (rfc) obj;
                tk2Var.K = rfcVar;
                TL_account.TL_connectedBot tL_connectedBot = (rfcVar == null || rfcVar.connected_bots.isEmpty()) ? null : tk2Var.K.connected_bots.get(0);
                tk2Var.L = tL_connectedBot;
                tk2Var.Q = tL_connectedBot == null ? null : tk2Var.getMessagesController().b2(Long.valueOf(tk2Var.L.bot_id));
                TL_account.TL_connectedBot tL_connectedBot2 = tk2Var.L;
                tk2Var.N = tL_connectedBot2 != null ? TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights) : TL_account.TL_businessBotRights.makeDefault();
                TL_account.TL_connectedBot tL_connectedBot3 = tk2Var.L;
                tk2Var.M = tL_connectedBot3 != null ? tL_connectedBot3.recipients.exclude_selected : true;
                n71 n71Var = tk2Var.w;
                if (n71Var != null) {
                    n71Var.i(tL_connectedBot3 != null ? tL_connectedBot3.recipients : null);
                }
                qce qceVar2 = tk2Var.c;
                if (qceVar2 != null && (kceVar2 = qceVar2.j3) != null) {
                    kceVar2.O(true);
                }
                tk2Var.i0(true);
                tk2Var.X = true;
                break;
            case 25:
                sp2 sp2Var = (sp2) obj2;
                sp2Var.n0.n.P = ((Float) obj).floatValue();
                rp2 rp2Var = sp2Var.n0;
                qp2 qp2Var = rp2Var.d;
                if (qp2Var != null) {
                    qp2Var.setVolume(rp2Var.n.P);
                    break;
                }
                break;
            case 26:
                as2 as2Var = (as2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = as2Var.n;
                boolean z4 = arrayList9 == null || arrayList9.isEmpty();
                as2Var.n = arrayList8;
                qce qceVar3 = as2Var.f;
                if (qceVar3 != null) {
                    qceVar3.j3.O(z4);
                    break;
                }
                break;
            case 27:
                ((sy2) obj2).k0((TL_account.TL_birthday) obj);
                break;
            case 28:
                ((g33) obj2).W0((Pair) obj);
                break;
            default:
                ((ul3) obj2).k0(true);
                break;
        }
    }
}
