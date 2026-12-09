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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ xf7(xi7 xi7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = xi7Var;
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
                xi7 xi7Var = (xi7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.f3(new ig7((Object) xi7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    bm.f3(new eg7((Object) xi7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                xi7 xi7Var2 = (xi7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                k75 k75Var = (k75) obj;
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
                            TLRPC.PhotoSize x = hf4.x(photo.sizes, dv7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                xi7Var2.getFileLoader().getClass();
                                File L = hf4.L(x, null, true, true);
                                xi7Var2.getFileLoader().getClass();
                                hf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = op9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = op9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                vs5.z().O(l, l2, ws5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = hf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                xi7Var2.getFileLoader().getClass();
                                File L2 = hf4.L(x2, null, true, true);
                                xi7Var2.getFileLoader().getClass();
                                hf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                xi7Var2.getFileLoader().getClass();
                                new File(str).renameTo(hf4.L(videoSize, "mp4", true, true));
                            }
                            xi7Var2.U0(-this.d);
                        }
                    }
                    xi7Var2.Z3(updates, false);
                    bm.f3(new le7(xi7Var2, k75Var, (byte) 3));
                    break;
                }
                break;
            case 2:
                final h3b h3bVar = (h3b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.f3(new Runnable() { // from class: k0b
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0273  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d3  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0379  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036b  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0265  */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v6 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        urb urbVar;
                        urb urbVar2;
                        TLRPC.Document document2;
                        p pVar;
                        View view;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        h3b h3bVar2;
                        ?? r12;
                        String str5;
                        float f;
                        float f2;
                        deVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        h3b h3bVar3 = h3b.this;
                        if (!z) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                h3bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        vy0 h = op9.h(1, h3bVar3.H0, h3bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(h3bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        lf0 lf0Var = new lf0(h3bVar3.getContext());
                        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        y7b.e1(imageReceiver, document3, dv7.p2);
                        linearLayout.addView(lf0Var, k1f.t(dv7.p2, dv7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(h3bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        lxb.X(textView, nwb.Hi, h3bVar3.H0);
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
                        int M = bm.M(21.0f);
                        int i2 = nwb.Di;
                        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i2, h3bVar3.H0));
                        hxb M2 = lxb.M(i2);
                        iwb iwbVar = h3bVar3.H0;
                        textView.setBackground(b0);
                        lxb.j(textView, b0, M2, null, iwbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, k1f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(h3bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        lxb.X(textView2, nwb.j5, h3bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, k1f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z2 = uniqueStarGiftValueInfo.value_is_average;
                        String str6 = str2;
                        if (z2) {
                            op9.r(null, null, 2131749344, new Object[]{str6}, textView2);
                        } else {
                            boolean z3 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str7 = str3;
                            if (z3) {
                                op9.r(null, null, 2131749339, new Object[]{str7}, textView2);
                            } else {
                                op9.r(null, null, 2131749336, new Object[]{str7}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(h3bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(h3bVar3, new yl5[1], frameLayout, (byte) 27);
                        urb urbVar3 = new urb(h3bVar3.getContext(), h3bVar3.H0);
                        frameLayout.addView(urbVar3, k1f.e(-1, -1, dv7.D1));
                        urbVar3.g(kh6.M0(2131749340, null), kh6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = kh6.M0(2131749341, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        urbVar3.g(M0, y7b.b1(false, k10.k(sb3, lj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            urbVar3.g(kh6.M0(2131749337, null), kh6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                urbVar = urbVar3;
                                urbVar.g(kh6.M0(2131749338, null), lj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    urbVar2 = urbVar;
                                    document2 = document3;
                                    pVar = pVar2;
                                    view = frameLayout;
                                } else {
                                    document2 = document3;
                                    pVar = pVar2;
                                    a1b a1bVar = new a1b(pVar, new h61[]{(h61) ((rrb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str6, (byte) 0);
                                    view = frameLayout;
                                    urb urbVar4 = urbVar;
                                    TableRow f3 = urbVar4.f(kh6.M0(2131749335, null), lj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", a1bVar, null);
                                    urbVar2 = urbVar4;
                                    f3.setOnClickListener(new lra(a1bVar, (byte) 4));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    a1b a1bVar2 = new a1b(pVar, new h61[]{(h61) ((rrb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str6, (byte) 1);
                                    TableRow f4 = urbVar2.f(kh6.M0(2131749343, null), lj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", a1bVar2, null);
                                    f4.setOnClickListener(new lra(a1bVar2, (byte) 5));
                                }
                                linearLayout.addView(view, k1f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    l61 l61Var = new l61(h3bVar3.H0, h3bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) kh6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    f2 = 2.0f;
                                    spannableStringBuilder.setSpan(new bn(document2, 1.5f, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) kh6.M0(2131749332, null));
                                    l61Var.i(bm.H2(spannableStringBuilder, false, bm.M(2.0f), bm.M(1.0f)), false, true);
                                    charSequence2 = " ";
                                    str5 = null;
                                    charSequence = "e";
                                    h3bVar2 = h3bVar3;
                                    r12 = 1;
                                    l61Var.setOnClickListener(new xg(h3bVar2, str6, j, (byte) 6));
                                    linearLayout.addView(l61Var, k1f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    h3bVar2 = h3bVar3;
                                    r12 = 1;
                                    str5 = null;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    l61 l61Var2 = new l61(h3bVar2.H0, h3bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) kh6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new bn(document2, 1.5f, l61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - r12, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) kh6.M0(2131749333, str5));
                                    l61Var2.i(bm.H2(spannableStringBuilder2, false, bm.M(f2), bm.M(f)), false, r12);
                                    l61Var2.setOnClickListener(new px8(h3bVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(l61Var2, k1f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            urbVar3.f(kh6.M0(2131749338, null), lj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + kh6.E(round, ' ') + "%", null, null);
                        }
                        urbVar = urbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(view, k1f.t(-1, -2, 7, 0, 0, 0, 12));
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
                final ndc ndcVar = (ndc) obj5;
                final pa7 pa7Var = (pa7) obj4;
                final e31 e31Var = (e31) obj3;
                final ji8 ji8Var = (ji8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ndcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    bm.f3(new Runnable() { // from class: ycc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            ji8 ji8Var2 = ji8Var;
                            e31 e31Var2 = e31Var;
                            String str6 = str5;
                            pa7 pa7Var2 = pa7Var;
                            ndc ndcVar2 = ndcVar;
                            ndcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = pa7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                    ndcVar2.N.remove(e31Var2);
                                    bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = pa7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                    ndcVar2.N.remove(e31Var2);
                                    bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        bm.f3(new nj3(ndcVar, pa7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, ji8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        bm.f3(new Runnable() { // from class: ycc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                ji8 ji8Var2 = ji8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                pa7 pa7Var2 = pa7Var;
                                ndc ndcVar2 = ndcVar;
                                ndcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = pa7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                        ndcVar2.N.remove(e31Var2);
                                        bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = pa7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                        ndcVar2.N.remove(e31Var2);
                                        bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ xf7(xi7 xi7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, k75 k75Var) {
        this.b = xi7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = k75Var;
    }

    public /* synthetic */ xf7(h3b h3bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = h3bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ xf7(ndc ndcVar, pa7 pa7Var, String str, e31 e31Var, ji8 ji8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = ndcVar;
        this.e = pa7Var;
        this.c = str;
        this.f = e31Var;
        this.g = ji8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
