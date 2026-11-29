// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ zb7(ye7 ye7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ye7Var;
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
                ye7 ye7Var = (ye7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    hm.c3(new pc7((Object) ye7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    break;
                } else {
                    hm.c3(new gc7((Object) ye7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                ye7 ye7Var2 = (ye7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                na5 na5Var = (na5) obj;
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
                            TLRPC.PhotoSize w = ad4.w(photo.sizes, op7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (w == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                ye7Var2.getFileLoader().getClass();
                                File J = ad4.J(w, null, true, true);
                                ye7Var2.getFileLoader().getClass();
                                ad4.J(fileLocation, null, true, true).renameTo(J);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = mk9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(w.location.volume_id);
                                sb2.append("_");
                                String l2 = mk9.l(sb2, w.location.local_id, "@50_50");
                                photo2 = photo;
                                dp5.z().N(l, l2, ep5.i(w, photo2), true);
                            }
                            TLRPC.PhotoSize w2 = ad4.w(photo2.sizes, 800, false, null, false);
                            if (w2 != null && fileLocation2 != null) {
                                ye7Var2.getFileLoader().getClass();
                                File J2 = ad4.J(w2, null, true, true);
                                ye7Var2.getFileLoader().getClass();
                                ad4.J(fileLocation2, null, true, true).renameTo(J2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ye7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ad4.J(videoSize, "mp4", true, true));
                            }
                            ye7Var2.V0(-this.d);
                        }
                    }
                    ye7Var2.Z3(updates, false);
                    hm.c3(new mp6((Object) ye7Var2, (Object) na5Var, (byte) 29));
                    break;
                }
                break;
            case 2:
                final sxa sxaVar = (sxa) obj5;
                final ie ieVar = (ie) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                hm.c3(new Runnable() { // from class: ava
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0274  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d5  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0379  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036b  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0266  */
                    /* JADX WARN: Type inference failed for: r14v3 */
                    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r14v5 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        hmb hmbVar;
                        hmb hmbVar2;
                        TLRPC.Document document2;
                        p pVar;
                        View view;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        sxa sxaVar2;
                        String str5;
                        ?? r14;
                        float f;
                        float f2;
                        ieVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        sxa sxaVar3 = sxa.this;
                        if (!z) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                sxaVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        my0 h = mk9.h(1, sxaVar3.J0, sxaVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(sxaVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        df0 df0Var = new df0(sxaVar3.getContext());
                        ImageReceiver imageReceiver = df0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        h2b.e1(imageReceiver, document3, op7.p2);
                        linearLayout.addView(df0Var, dve.t(op7.p2, op7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(sxaVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        asb.X(textView, brb.Ji, sxaVar3.J0);
                        textView.setTypeface(hm.o());
                        textView.setPadding(hm.L(20.0f), 0, hm.L(20.0f), 0);
                        int L = hm.L(21.0f);
                        int i2 = brb.Fi;
                        ShapeDrawable b0 = brb.b0(L, brb.v0(i2, sxaVar3.J0));
                        wrb M = asb.M(i2);
                        wqb wqbVar = sxaVar3.J0;
                        textView.setBackground(b0);
                        asb.j(textView, b0, M, null, wqbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, dve.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(sxaVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        asb.X(textView2, brb.j5, sxaVar3.J0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, dve.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z2 = uniqueStarGiftValueInfo.value_is_average;
                        String str6 = str2;
                        if (z2) {
                            mk9.r(null, null, 2131749328, new Object[]{str6}, textView2);
                        } else {
                            boolean z3 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str7 = str3;
                            if (z3) {
                                mk9.r(null, null, 2131749323, new Object[]{str7}, textView2);
                            } else {
                                mk9.r(null, null, 2131749320, new Object[]{str7}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(sxaVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(sxaVar3, new ei5[1], frameLayout, (byte) 26);
                        hmb hmbVar3 = new hmb(sxaVar3.getContext(), sxaVar3.J0);
                        frameLayout.addView(hmbVar3, dve.e(-1, -1, op7.D1));
                        hmbVar3.g(nd6.M0(2131749324, null), nd6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = nd6.M0(2131749325, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        hmbVar3.g(M0, h2b.b1(false, b10.k(sb3, dj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            hmbVar3.g(nd6.M0(2131749321, null), nd6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                hmbVar = hmbVar3;
                                hmbVar.g(nd6.M0(2131749322, null), dj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    hmbVar2 = hmbVar;
                                    document2 = document3;
                                    pVar = pVar2;
                                    view = frameLayout;
                                } else {
                                    document2 = document3;
                                    pVar = pVar2;
                                    iva ivaVar = new iva(pVar, new y51[]{(y51) ((emb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str6, (byte) 0);
                                    view = frameLayout;
                                    hmb hmbVar4 = hmbVar;
                                    TableRow f3 = hmbVar4.f(nd6.M0(2131749319, null), dj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", ivaVar, null);
                                    hmbVar2 = hmbVar4;
                                    f3.setOnClickListener(new ama(ivaVar, (byte) 3));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    iva ivaVar2 = new iva(pVar, new y51[]{(y51) ((emb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str6, (byte) 1);
                                    TableRow f4 = hmbVar2.f(nd6.M0(2131749327, null), dj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", ivaVar2, null);
                                    f4.setOnClickListener(new ama(ivaVar2, (byte) 4));
                                }
                                linearLayout.addView(view, dve.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    c61 c61Var = new c61(sxaVar3.J0, sxaVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) nd6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    f2 = 2.0f;
                                    spannableStringBuilder.setSpan(new hn(document2, 1.5f, c61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    str5 = null;
                                    spannableStringBuilder.append((CharSequence) nd6.M0(2131749316, null));
                                    c61Var.i(hm.E2(spannableStringBuilder, false, hm.L(2.0f), hm.L(1.0f)), false, true);
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    sxaVar2 = sxaVar3;
                                    r14 = 1;
                                    c61Var.setOnClickListener(new dh(sxaVar2, str6, j, (byte) 6));
                                    linearLayout.addView(c61Var, dve.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    sxaVar2 = sxaVar3;
                                    str5 = null;
                                    r14 = 1;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    c61 c61Var2 = new c61(sxaVar2.J0, sxaVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) nd6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new hn(document2, 1.5f, c61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - r14, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) nd6.M0(2131749317, str5));
                                    c61Var2.i(hm.E2(spannableStringBuilder2, false, hm.L(f2), hm.L(f)), false, r14);
                                    c61Var2.setOnClickListener(new y09(sxaVar2, uniqueStarGiftValueInfo, (byte) 17));
                                    linearLayout.addView(c61Var2, dve.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.O = linearLayout;
                                h.show();
                            }
                            hmbVar3.f(nd6.M0(2131749322, null), dj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + nd6.E(round, ' ') + "%", null, null);
                        }
                        hmbVar = hmbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(view, dve.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        h.O = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final b8c b8cVar = (b8c) obj5;
                final s67 s67Var = (s67) obj4;
                final v21 v21Var = (v21) obj3;
                final wc8 wc8Var = (wc8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                b8cVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    hm.c3(new Runnable() { // from class: n7c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            wc8 wc8Var2 = wc8Var;
                            v21 v21Var2 = v21Var;
                            String str6 = str5;
                            s67 s67Var2 = s67Var;
                            b8c b8cVar2 = b8cVar;
                            b8cVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = s67Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                    b8cVar2.M.remove(v21Var2);
                                    hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = s67Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                    b8cVar2.M.remove(v21Var2);
                                    hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        hm.c3(new mi3(b8cVar, s67Var, str5, tL_textWithEntities, arrayList.get(0), v21Var, wc8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        hm.c3(new Runnable() { // from class: n7c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                wc8 wc8Var2 = wc8Var;
                                v21 v21Var2 = v21Var;
                                String str6 = str5;
                                s67 s67Var2 = s67Var;
                                b8c b8cVar2 = b8cVar;
                                b8cVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = s67Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                        b8cVar2.M.remove(v21Var2);
                                        hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = s67Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                        b8cVar2.M.remove(v21Var2);
                                        hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ zb7(ye7 ye7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, na5 na5Var) {
        this.b = ye7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = na5Var;
    }

    public /* synthetic */ zb7(sxa sxaVar, ie ieVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = sxaVar;
        this.e = ieVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ zb7(b8c b8cVar, s67 s67Var, String str, v21 v21Var, wc8 wc8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = b8cVar;
        this.e = s67Var;
        this.c = str;
        this.f = v21Var;
        this.g = wc8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
