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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ xd7(yg7 yg7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = yg7Var;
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
                yg7 yg7Var = (yg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    ol.d3(new oe7((Object) yg7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    break;
                } else {
                    ol.d3(new ee7((Object) yg7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                yg7 yg7Var2 = (yg7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ul4 ul4Var = (ul4) obj;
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
                            TLRPC.PhotoSize x = pe4.x(photo.sizes, ds7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                yg7Var2.getFileLoader().getClass();
                                File L = pe4.L(x, null, true, true);
                                yg7Var2.getFileLoader().getClass();
                                pe4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = cn9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = cn9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                br5.z().O(l, l2, cr5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = pe4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                yg7Var2.getFileLoader().getClass();
                                File L2 = pe4.L(x2, null, true, true);
                                yg7Var2.getFileLoader().getClass();
                                pe4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                yg7Var2.getFileLoader().getClass();
                                new File(str).renameTo(pe4.L(videoSize, "mp4", true, true));
                            }
                            yg7Var2.U0(-this.d);
                        }
                    }
                    yg7Var2.X3(updates, false);
                    ol.d3(new lr6((Object) yg7Var2, (Object) ul4Var, (byte) 28));
                    break;
                }
                break;
            case 2:
                final p0b p0bVar = (p0b) obj5;
                final pd pdVar = (pd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                ol.d3(new Runnable() { // from class: vxa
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
                        dpb dpbVar;
                        TLRPC.Document document2;
                        String str5;
                        dpb dpbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        p0b p0bVar2;
                        float f;
                        float f2;
                        boolean z;
                        pdVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        p0b p0bVar3 = p0b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                p0bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        ky0 h = cn9.h(1, p0bVar3.H0, p0bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(p0bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        af0 af0Var = new af0(p0bVar3.getContext());
                        ImageReceiver imageReceiver = af0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        e5b.e1(imageReceiver, document3, ds7.p2);
                        linearLayout.addView(af0Var, sye.t(ds7.p2, ds7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(p0bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        uub.X(textView, wtb.Ji, p0bVar3.H0);
                        textView.setTypeface(ol.o());
                        textView.setPadding(ol.M(20.0f), 0, ol.M(20.0f), 0);
                        int M = ol.M(21.0f);
                        int i2 = wtb.Fi;
                        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i2, p0bVar3.H0));
                        qub M2 = uub.M(i2);
                        rtb rtbVar = p0bVar3.H0;
                        textView.setBackground(b0);
                        uub.j(textView, b0, M2, null, rtbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, sye.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(p0bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        uub.X(textView2, wtb.j5, p0bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, sye.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            cn9.r(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                cn9.r(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                cn9.r(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(p0bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(p0bVar3, new ek5[1], frameLayout, (byte) 27);
                        dpb dpbVar3 = new dpb(p0bVar3.getContext(), p0bVar3.H0);
                        frameLayout.addView(dpbVar3, sye.e(-1, -1, ds7.D1));
                        dpbVar3.g(of6.M0(2131749348, null), of6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = of6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        dpbVar3.g(M0, e5b.b1(false, z00.k(sb3, aj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            dpbVar3.g(of6.M0(2131749345, null), of6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                dpbVar = dpbVar3;
                                dpbVar.g(of6.M0(2131749346, null), aj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    dpbVar2 = dpbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    eya eyaVar = new eya(pVar, new w51[]{(w51) ((apb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    dpb dpbVar4 = dpbVar;
                                    TableRow f3 = dpbVar4.f(of6.M0(2131749343, null), aj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", eyaVar, null);
                                    dpbVar2 = dpbVar4;
                                    f3.setOnClickListener(new fya(eyaVar, (byte) 0));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    eya eyaVar2 = new eya(pVar, new w51[]{(w51) ((apb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = dpbVar2.f(of6.M0(2131749351, str5), aj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", eyaVar2, null);
                                    f4.setOnClickListener(new fya(eyaVar2, (byte) 1));
                                }
                                linearLayout.addView(frameLayout, sye.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    a61 a61Var = new a61(p0bVar3.H0, p0bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) of6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new om(document2, 1.5f, a61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) of6.M0(2131749340, null));
                                    a61Var.i(ol.F2(spannableStringBuilder, false, ol.M(2.0f), ol.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    p0bVar2 = p0bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    a61Var.setOnClickListener(new kg(p0bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(a61Var, sye.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    p0bVar2 = p0bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    a61 a61Var2 = new a61(p0bVar2.H0, p0bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) of6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new om(document2, 1.5f, a61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) of6.M0(2131749341, str6));
                                    a61Var2.i(ol.F2(spannableStringBuilder2, false, ol.M(f2), ol.M(f)), false, z);
                                    a61Var2.setOnClickListener(new v29(p0bVar2, uniqueStarGiftValueInfo, (byte) 19));
                                    linearLayout.addView(a61Var2, sye.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            dpbVar3.f(of6.M0(2131749346, null), aj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + of6.E(round, ' ') + "%", null, null);
                        }
                        dpbVar = dpbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, sye.t(-1, -2, 7, 0, 0, 0, 12));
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
                final yac yacVar = (yac) obj5;
                final s87 s87Var = (s87) obj4;
                final t21 t21Var = (t21) obj3;
                final of8 of8Var = (of8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                yacVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    ol.d3(new Runnable() { // from class: kac
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            of8 of8Var2 = of8Var;
                            t21 t21Var2 = t21Var;
                            String str6 = str5;
                            s87 s87Var2 = s87Var;
                            yac yacVar2 = yacVar;
                            yacVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = s87Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    yacVar2.getMessagesStorage().Z1(t21Var2.a, s87Var2.k);
                                    yacVar2.M.remove(t21Var2);
                                    ol.e3(of8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = s87Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    yacVar2.getMessagesStorage().Z1(t21Var2.a, s87Var2.k);
                                    yacVar2.M.remove(t21Var2);
                                    ol.e3(of8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        ol.d3(new cj3(yacVar, s87Var, str5, tL_textWithEntities, arrayList.get(0), t21Var, of8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        ol.d3(new Runnable() { // from class: kac
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                of8 of8Var2 = of8Var;
                                t21 t21Var2 = t21Var;
                                String str6 = str5;
                                s87 s87Var2 = s87Var;
                                yac yacVar2 = yacVar;
                                yacVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = s87Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        yacVar2.getMessagesStorage().Z1(t21Var2.a, s87Var2.k);
                                        yacVar2.M.remove(t21Var2);
                                        ol.e3(of8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = s87Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        yacVar2.getMessagesStorage().Z1(t21Var2.a, s87Var2.k);
                                        yacVar2.M.remove(t21Var2);
                                        ol.e3(of8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ xd7(yg7 yg7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ul4 ul4Var) {
        this.b = yg7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ul4Var;
    }

    public /* synthetic */ xd7(p0b p0bVar, pd pdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = p0bVar;
        this.e = pdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ xd7(yac yacVar, s87 s87Var, String str, t21 t21Var, of8 of8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = yacVar;
        this.e = s87Var;
        this.c = str;
        this.f = t21Var;
        this.g = of8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
