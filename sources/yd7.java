// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ yd7(ah7 ah7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ah7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    pl.e3(new pe7((Object) ah7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    pl.e3(new ae7((Object) ah7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                ah7 ah7Var2 = (ah7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                vl4 vl4Var = (vl4) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewChannelMessage) update).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (update instanceof TL_update.TL_updateNewMessage) {
                                        TLRPC.MessageAction messageAction2 = ((TL_update.TL_updateNewMessage) update).message.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                            photo = messageAction2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = qe4.x(photo.sizes, es7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                ah7Var2.getFileLoader().getClass();
                                File L = qe4.L(x, null, true, true);
                                ah7Var2.getFileLoader().getClass();
                                qe4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = ep9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = ep9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                dr5.z().O(k, k2, er5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = qe4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ah7Var2.getFileLoader().getClass();
                                File L2 = qe4.L(x2, null, true, true);
                                ah7Var2.getFileLoader().getClass();
                                qe4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ah7Var2.getFileLoader().getClass();
                                new File(str).renameTo(qe4.L(videoSize, "mp4", true, true));
                            }
                            ah7Var2.U0(-this.d);
                        }
                    }
                    ah7Var2.Z3(updates, false);
                    pl.e3(new nr6((Object) ah7Var2, (Object) vl4Var, (byte) 28));
                    break;
                }
                break;
            case 2:
                final q0b q0bVar = (q0b) obj5;
                final qd qdVar = (qd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                pl.e3(new Runnable() { // from class: wxa
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0272  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d4  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0375  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0366  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0264  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        epb epbVar;
                        TLRPC.Document document2;
                        String str5;
                        epb epbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        q0b q0bVar2;
                        float f;
                        float f2;
                        boolean z;
                        qdVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        q0b q0bVar3 = q0b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                q0bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        ly0 g = ep9.g(1, q0bVar3.H0, q0bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(q0bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        bf0 bf0Var = new bf0(q0bVar3.getContext());
                        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        f5b.e1(imageReceiver, document3, es7.p2);
                        linearLayout.addView(bf0Var, sye.t(es7.p2, es7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(q0bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        uub.X(textView, wtb.Ji, q0bVar3.H0);
                        textView.setTypeface(pl.o());
                        textView.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
                        int M = pl.M(21.0f);
                        int i2 = wtb.Fi;
                        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i2, q0bVar3.H0));
                        qub M2 = uub.M(i2);
                        stb stbVar = q0bVar3.H0;
                        textView.setBackground(b0);
                        uub.j(textView, b0, M2, null, stbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, sye.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(q0bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        uub.X(textView2, wtb.j5, q0bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, sye.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            ep9.q(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                ep9.q(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                ep9.q(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(q0bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(q0bVar3, new gk5[1], frameLayout, (byte) 27);
                        epb epbVar3 = new epb(q0bVar3.getContext(), q0bVar3.H0);
                        frameLayout.addView(epbVar3, sye.e(-1, -1, es7.D1));
                        epbVar3.g(qf6.M0(2131749348, null), qf6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = qf6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        epbVar3.g(M0, f5b.b1(false, a10.k(sb3, bj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            epbVar3.g(qf6.M0(2131749345, null), qf6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                epbVar = epbVar3;
                                epbVar.g(qf6.M0(2131749346, null), bj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    epbVar2 = epbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    fya fyaVar = new fya(pVar, new x51[]{(x51) ((bpb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    epb epbVar4 = epbVar;
                                    TableRow f3 = epbVar4.f(qf6.M0(2131749343, null), bj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", fyaVar, null);
                                    epbVar2 = epbVar4;
                                    f3.setOnClickListener(new gya(fyaVar, (byte) 0));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    fya fyaVar2 = new fya(pVar, new x51[]{(x51) ((bpb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = epbVar2.f(qf6.M0(2131749351, str5), bj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", fyaVar2, null);
                                    f4.setOnClickListener(new gya(fyaVar2, (byte) 1));
                                }
                                linearLayout.addView(frameLayout, sye.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    b61 b61Var = new b61(q0bVar3.H0, q0bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) qf6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new pm(document2, 1.5f, b61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) qf6.M0(2131749340, null));
                                    b61Var.i(pl.G2(spannableStringBuilder, false, pl.M(2.0f), pl.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    q0bVar2 = q0bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    b61Var.setOnClickListener(new lg(q0bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(b61Var, sye.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    q0bVar2 = q0bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    b61 b61Var2 = new b61(q0bVar2.H0, q0bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) qf6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new pm(document2, 1.5f, b61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) qf6.M0(2131749341, str6));
                                    b61Var2.i(pl.G2(spannableStringBuilder2, false, pl.M(f2), pl.M(f)), false, z);
                                    b61Var2.setOnClickListener(new w29(q0bVar2, uniqueStarGiftValueInfo, (byte) 19));
                                    linearLayout.addView(b61Var2, sye.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                g.N = linearLayout;
                                g.show();
                            }
                            epbVar3.f(qf6.M0(2131749346, null), bj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + qf6.E(round, ' ') + "%", null, null);
                        }
                        epbVar = epbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, sye.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        g.N = linearLayout;
                        g.show();
                    }
                });
                break;
            default:
                final zac zacVar = (zac) obj5;
                final u87 u87Var = (u87) obj4;
                final u21 u21Var = (u21) obj3;
                final pf8 pf8Var = (pf8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                zacVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    pl.e3(new Runnable() { // from class: lac
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            pf8 pf8Var2 = pf8Var;
                            u21 u21Var2 = u21Var;
                            String str6 = str5;
                            u87 u87Var2 = u87Var;
                            zac zacVar2 = zacVar;
                            zacVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = u87Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    zacVar2.getMessagesStorage().a2(u21Var2.a, u87Var2.k);
                                    zacVar2.M.remove(u21Var2);
                                    pl.f3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = u87Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    zacVar2.getMessagesStorage().a2(u21Var2.a, u87Var2.k);
                                    zacVar2.M.remove(u21Var2);
                                    pl.f3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        pl.e3(new dj3(zacVar, u87Var, str5, tL_textWithEntities, arrayList.get(0), u21Var, pf8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        pl.e3(new Runnable() { // from class: lac
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                pf8 pf8Var2 = pf8Var;
                                u21 u21Var2 = u21Var;
                                String str6 = str5;
                                u87 u87Var2 = u87Var;
                                zac zacVar2 = zacVar;
                                zacVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = u87Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        zacVar2.getMessagesStorage().a2(u21Var2.a, u87Var2.k);
                                        zacVar2.M.remove(u21Var2);
                                        pl.f3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = u87Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        zacVar2.getMessagesStorage().a2(u21Var2.a, u87Var2.k);
                                        zacVar2.M.remove(u21Var2);
                                        pl.f3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ yd7(ah7 ah7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, vl4 vl4Var) {
        this.b = ah7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = vl4Var;
    }

    public /* synthetic */ yd7(q0b q0bVar, qd qdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = q0bVar;
        this.e = qdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ yd7(zac zacVar, u87 u87Var, String str, u21 u21Var, pf8 pf8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = zacVar;
        this.e = u87Var;
        this.c = str;
        this.f = u21Var;
        this.g = pf8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
