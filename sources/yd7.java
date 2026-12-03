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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ yd7(zg7 zg7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = zg7Var;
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
                zg7 zg7Var = (zg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    ol.d3(new pe7((Object) zg7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    break;
                } else {
                    ol.d3(new fe7((Object) zg7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                zg7 zg7Var2 = (zg7) obj5;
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
                                zg7Var2.getFileLoader().getClass();
                                File L = qe4.L(x, null, true, true);
                                zg7Var2.getFileLoader().getClass();
                                qe4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = dn9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = dn9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                cr5.z().O(l, l2, dr5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = qe4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                zg7Var2.getFileLoader().getClass();
                                File L2 = qe4.L(x2, null, true, true);
                                zg7Var2.getFileLoader().getClass();
                                qe4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                zg7Var2.getFileLoader().getClass();
                                new File(str).renameTo(qe4.L(videoSize, "mp4", true, true));
                            }
                            zg7Var2.U0(-this.d);
                        }
                    }
                    zg7Var2.X3(updates, false);
                    ol.d3(new mr6((Object) zg7Var2, (Object) vl4Var, (byte) 28));
                    break;
                }
                break;
            case 2:
                final q0b q0bVar = (q0b) obj5;
                final pd pdVar = (pd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                ol.d3(new Runnable() { // from class: wxa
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
                        pdVar.dismiss();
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
                        ky0 h = dn9.h(1, q0bVar3.H0, q0bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(q0bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        af0 af0Var = new af0(q0bVar3.getContext());
                        ImageReceiver imageReceiver = af0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        f5b.e1(imageReceiver, document3, es7.p2);
                        linearLayout.addView(af0Var, tye.t(es7.p2, es7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(q0bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        vub.X(textView, xtb.Ji, q0bVar3.H0);
                        textView.setTypeface(ol.o());
                        textView.setPadding(ol.M(20.0f), 0, ol.M(20.0f), 0);
                        int M = ol.M(21.0f);
                        int i2 = xtb.Fi;
                        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i2, q0bVar3.H0));
                        rub M2 = vub.M(i2);
                        stb stbVar = q0bVar3.H0;
                        textView.setBackground(b0);
                        vub.j(textView, b0, M2, null, stbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, tye.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(q0bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        vub.X(textView2, xtb.j5, q0bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, tye.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            dn9.r(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                dn9.r(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                dn9.r(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(q0bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(q0bVar3, new fk5[1], frameLayout, (byte) 27);
                        epb epbVar3 = new epb(q0bVar3.getContext(), q0bVar3.H0);
                        frameLayout.addView(epbVar3, tye.e(-1, -1, es7.D1));
                        epbVar3.g(pf6.M0(2131749348, null), pf6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = pf6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        epbVar3.g(M0, f5b.b1(false, z00.k(sb3, aj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            epbVar3.g(pf6.M0(2131749345, null), pf6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                epbVar = epbVar3;
                                epbVar.g(pf6.M0(2131749346, null), aj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    epbVar2 = epbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    fya fyaVar = new fya(pVar, new w51[]{(w51) ((bpb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    epb epbVar4 = epbVar;
                                    TableRow f3 = epbVar4.f(pf6.M0(2131749343, null), aj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", fyaVar, null);
                                    epbVar2 = epbVar4;
                                    f3.setOnClickListener(new gya(fyaVar, (byte) 0));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    fya fyaVar2 = new fya(pVar, new w51[]{(w51) ((bpb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = epbVar2.f(pf6.M0(2131749351, str5), aj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", fyaVar2, null);
                                    f4.setOnClickListener(new gya(fyaVar2, (byte) 1));
                                }
                                linearLayout.addView(frameLayout, tye.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    a61 a61Var = new a61(q0bVar3.H0, q0bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) pf6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new om(document2, 1.5f, a61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) pf6.M0(2131749340, null));
                                    a61Var.i(ol.F2(spannableStringBuilder, false, ol.M(2.0f), ol.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    q0bVar2 = q0bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    a61Var.setOnClickListener(new kg(q0bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(a61Var, tye.t(-1, 42, 7, 0, 0, 0, 2));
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
                                    a61 a61Var2 = new a61(q0bVar2.H0, q0bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) pf6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new om(document2, 1.5f, a61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) pf6.M0(2131749341, str6));
                                    a61Var2.i(ol.F2(spannableStringBuilder2, false, ol.M(f2), ol.M(f)), false, z);
                                    a61Var2.setOnClickListener(new w29(q0bVar2, uniqueStarGiftValueInfo, (byte) 19));
                                    linearLayout.addView(a61Var2, tye.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            epbVar3.f(pf6.M0(2131749346, null), aj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + pf6.E(round, ' ') + "%", null, null);
                        }
                        epbVar = epbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, tye.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        h.N = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final zac zacVar = (zac) obj5;
                final t87 t87Var = (t87) obj4;
                final t21 t21Var = (t21) obj3;
                final pf8 pf8Var = (pf8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                zacVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    ol.d3(new Runnable() { // from class: lac
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            pf8 pf8Var2 = pf8Var;
                            t21 t21Var2 = t21Var;
                            String str6 = str5;
                            t87 t87Var2 = t87Var;
                            zac zacVar2 = zacVar;
                            zacVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = t87Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                    zacVar2.M.remove(t21Var2);
                                    ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = t87Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                    zacVar2.M.remove(t21Var2);
                                    ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        ol.d3(new cj3(zacVar, t87Var, str5, tL_textWithEntities, arrayList.get(0), t21Var, pf8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        ol.d3(new Runnable() { // from class: lac
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                pf8 pf8Var2 = pf8Var;
                                t21 t21Var2 = t21Var;
                                String str6 = str5;
                                t87 t87Var2 = t87Var;
                                zac zacVar2 = zacVar;
                                zacVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = t87Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                        zacVar2.M.remove(t21Var2);
                                        ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = t87Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                        zacVar2.M.remove(t21Var2);
                                        ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ yd7(zg7 zg7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, vl4 vl4Var) {
        this.b = zg7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = vl4Var;
    }

    public /* synthetic */ yd7(q0b q0bVar, pd pdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = q0bVar;
        this.e = pdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ yd7(zac zacVar, t87 t87Var, String str, t21 t21Var, pf8 pf8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = zacVar;
        this.e = t87Var;
        this.c = str;
        this.f = t21Var;
        this.g = pf8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
