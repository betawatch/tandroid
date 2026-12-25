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
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zm7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ zm7(cq7 cq7Var, long j, String str, Runnable runnable, e eVar, TLMethod_channels_updateUsername tLMethod_channels_updateUsername, Runnable runnable2) {
        this.b = cq7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tLMethod_channels_updateUsername;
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
                cq7 cq7Var = (cq7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = (TLMethod_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    cn.g3(new rn7((byte) 1, (Object) cq7Var, (Object) eVar, (Object) tLMethod_channels_updateUsername, (Object) runnable2, tL_error));
                    break;
                } else {
                    cn.g3(new bn7((Object) cq7Var, this.d, (Object) this.c, (Object) runnable, (byte) 16));
                    break;
                }
            case 1:
                cq7 cq7Var2 = (cq7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                w85 w85Var = (w85) obj;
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
                            TLRPC.PhotoSize y = mk4.y(photo.sizes, v28.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                cq7Var2.getFileLoader().getClass();
                                File M = mk4.M(y, null, true, true);
                                cq7Var2.getFileLoader().getClass();
                                mk4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String j = bxb.j(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String j2 = bxb.j(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                sz5.z().O(j, j2, tz5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = mk4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                cq7Var2.getFileLoader().getClass();
                                File M2 = mk4.M(y2, null, true, true);
                                cq7Var2.getFileLoader().getClass();
                                mk4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                cq7Var2.getFileLoader().getClass();
                                new File(str).renameTo(mk4.M(videoSize, "mp4", true, true));
                            }
                            cq7Var2.W0(-this.d);
                        }
                    }
                    cq7Var2.e4(updates, false);
                    cn.g3(new td7(cq7Var2, w85Var, (byte) 10));
                    break;
                }
                break;
            case 2:
                final ndb ndbVar = (ndb) obj5;
                final ef efVar = (ef) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j3 = this.d;
                cn.g3(new Runnable() { // from class: uab
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0274  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d8  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0379  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036a  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0266  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        l2c l2cVar;
                        TLRPC.Document document2;
                        String str5;
                        l2c l2cVar2;
                        o oVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        ndb ndbVar2;
                        float f;
                        float f2;
                        boolean z;
                        efVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        ndb ndbVar3 = ndb.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                ndbVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        h01 h = hd9.h(1, ndbVar3.K0, ndbVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(ndbVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        yg0 yg0Var = new yg0(ndbVar3.getContext());
                        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        eib.m1(imageReceiver, document3, v28.p2);
                        linearLayout.addView(yg0Var, eff.t(v28.p2, v28.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(ndbVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        f8c.X(textView, d7c.Bi, ndbVar3.K0);
                        textView.setTypeface(cn.o());
                        textView.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
                        int M3 = cn.M(21.0f);
                        int i2 = d7c.xi;
                        ShapeDrawable Z = d7c.Z(M3, d7c.u0(i2, ndbVar3.K0));
                        b8c M4 = f8c.M(i2);
                        z6c z6cVar = ndbVar3.K0;
                        textView.setBackground(Z);
                        f8c.j(textView, Z, M4, null, z6cVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, eff.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(ndbVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        f8c.X(textView2, d7c.d5, ndbVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, eff.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            hd9.q(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                hd9.q(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                hd9.q(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(ndbVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        o oVar2 = new o(ndbVar3, new ss5[1], frameLayout, (byte) 28);
                        l2c l2cVar3 = new l2c(ndbVar3.getContext(), ndbVar3.K0);
                        frameLayout.addView(l2cVar3, eff.e(-1, -1, v28.D1));
                        l2cVar3.g(uo6.M0(2131749245, null), uo6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = uo6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        l2cVar3.g(M0, eib.j1(false, y50.k(sb3, yk0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            l2cVar3.g(uo6.M0(2131749242, null), uo6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                l2cVar = l2cVar3;
                                l2cVar.g(uo6.M0(2131749243, null), yk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    l2cVar2 = l2cVar;
                                    oVar = oVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    oVar = oVar2;
                                    bbb bbbVar = new bbb(oVar, new z71[]{(z71) ((i2c) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    l2c l2cVar4 = l2cVar;
                                    TableRow f3 = l2cVar4.f(uo6.M0(2131749240, null), yk0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", bbbVar, null);
                                    l2cVar2 = l2cVar4;
                                    f3.setOnClickListener(new usa(bbbVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    bbb bbbVar2 = new bbb(oVar, new z71[]{(z71) ((i2c) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = l2cVar2.f(uo6.M0(2131749248, str5), yk0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", bbbVar2, null);
                                    f4.setOnClickListener(new usa(bbbVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, eff.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    d81 d81Var = new d81(ndbVar3.K0, ndbVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) uo6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new co(document2, 1.5f, d81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) uo6.M0(2131749237, null));
                                    d81Var.i(cn.I2(spannableStringBuilder, false, cn.M(2.0f), cn.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    ndbVar2 = ndbVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    d81Var.setOnClickListener(new yh(ndbVar2, str7, j3, (byte) 6));
                                    linearLayout.addView(d81Var, eff.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    ndbVar2 = ndbVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    d81 d81Var2 = new d81(ndbVar2.K0, ndbVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) uo6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new co(document2, 1.5f, d81Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) uo6.M0(2131749238, str6));
                                    d81Var2.i(cn.I2(spannableStringBuilder2, false, cn.M(f2), cn.M(f)), false, z);
                                    d81Var2.setOnClickListener(new t59(ndbVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(d81Var2, eff.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.Q = linearLayout;
                                h.show();
                            }
                            l2cVar3.f(uo6.M0(2131749243, null), yk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + uo6.E(round, ' ') + "%", null, null);
                        }
                        l2cVar = l2cVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, eff.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        h.Q = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final yoc yocVar = (yoc) obj5;
                final qh7 qh7Var = (qh7) obj4;
                final u41 u41Var = (u41) obj3;
                final lq8 lq8Var = (lq8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                yocVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j4 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    cn.g3(new Runnable() { // from class: joc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j5 = j4;
                            lq8 lq8Var2 = lq8Var;
                            u41 u41Var2 = u41Var;
                            String str6 = str5;
                            qh7 qh7Var2 = qh7Var;
                            yoc yocVar2 = yocVar;
                            yocVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = qh7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    yocVar2.getMessagesStorage().c2(u41Var2.a, qh7Var2.k);
                                    yocVar2.Q.remove(u41Var2);
                                    cn.h3(lq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                    break;
                                default:
                                    TLRPC.Message message2 = qh7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    yocVar2.getMessagesStorage().c2(u41Var2.a, qh7Var2.k);
                                    yocVar2.Q.remove(u41Var2);
                                    cn.h3(lq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        cn.g3(new nn3(yocVar, qh7Var, str5, tL_textWithEntities, arrayList.get(0), u41Var, lq8Var, j4));
                        break;
                    } else {
                        final byte b3 = 0;
                        cn.g3(new Runnable() { // from class: joc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j5 = j4;
                                lq8 lq8Var2 = lq8Var;
                                u41 u41Var2 = u41Var;
                                String str6 = str5;
                                qh7 qh7Var2 = qh7Var;
                                yoc yocVar2 = yocVar;
                                yocVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = qh7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        yocVar2.getMessagesStorage().c2(u41Var2.a, qh7Var2.k);
                                        yocVar2.Q.remove(u41Var2);
                                        cn.h3(lq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = qh7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        yocVar2.getMessagesStorage().c2(u41Var2.a, qh7Var2.k);
                                        yocVar2.Q.remove(u41Var2);
                                        cn.h3(lq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ zm7(cq7 cq7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, w85 w85Var) {
        this.b = cq7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = w85Var;
    }

    public /* synthetic */ zm7(ndb ndbVar, ef efVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = ndbVar;
        this.e = efVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ zm7(yoc yocVar, qh7 qh7Var, String str, u41 u41Var, lq8 lq8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = yocVar;
        this.e = qh7Var;
        this.c = str;
        this.f = u41Var;
        this.g = lq8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
