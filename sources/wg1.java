// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wg1 extends e implements kp7 {
    public static int R0 = 10;
    public static final int[] S0 = {op7.T, op7.r, op7.s, op7.C, op7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final kg1 D0;
    public ey6 E;
    public ng1 E0;
    public tg1 F;
    public final ArrayList F0;
    public TextView G;
    public final zj6 G0;
    public fw1 H;
    public ig1 H0;
    public FrameLayout I;
    public int I0;
    public i92 J;
    public eg1 J0;
    public LinearLayout K;
    public bd2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final vg1 M0;
    public dm1 N;
    public long N0;
    public r7 O;
    public int O0;
    public long P;
    public int P0;
    public boolean Q;
    public final RectF Q0;
    public boolean R;
    public AnimatorSet S;
    public boolean T;
    public final int[] U;
    public boolean V;
    public boolean W;
    public i02 X;
    public ug1 Y;
    public s67 Z;
    public final l15 a;
    public TLRPC.ChannelParticipant a0;
    public final lm0 b;
    public FrameLayout b0;
    public final lm0 c;
    public ImageView c0;
    public final as3 d;
    public yoa d0;
    public final int e;
    public zd e0;
    public final TLRPC.Chat f;
    public jy f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final zj6 m0;
    public FrameLayout n;
    public final zj6 n0;
    public final HashMap o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public View r;
    public final HashSet r0;
    public RadialProgressView s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public ArrayList v0;
    public fv w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public zs y;
    public zj6 y0;
    public final qo z0;

    public wg1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new zj6();
        this.n0 = new zj6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new qo(S0);
        this.A0 = new HashMap();
        this.D0 = new kg1(this);
        this.F0 = new ArrayList();
        this.G0 = new zj6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new vg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        o05 o05Var = this.glassEngine;
        o05Var.a = new bg1(this);
        o05Var.d = new z05(hm.L(48.0f));
        l15 l15Var = new l15();
        this.a = l15Var;
        lm0 lm0Var = new lm0(l15Var, l15Var, l15Var);
        this.b = lm0Var;
        lm0Var.j = this.glassEngine;
        if (Build.VERSION.SDK_INT < 31 || !rha.f()) {
            this.d = null;
            this.e = 0;
            lm0 lm0Var2 = new lm0(l15Var, l15Var, l15Var);
            this.c = lm0Var2;
            lm0Var2.j = this.glassEngine;
        } else {
            as3 as3Var = new as3(false);
            this.d = as3Var;
            this.glassEngine.a(as3Var);
            k15 k15Var = new k15(l15Var);
            k15Var.d = as3Var;
            k15Var.e = -3;
            k15Var.f = l15Var;
            if (ga6.e(262144)) {
                k15 k15Var2 = new k15(l15Var);
                k15Var2.d = as3Var;
                k15Var2.e = -2;
                k15Var2.f = l15Var;
                lm0 lm0Var3 = new lm0(k15Var2, k15Var2, k15Var2);
                this.c = lm0Var3;
                lm0Var3.j = this.glassEngine;
                int L = ga6.e(262144) ? hm.L(8.0f) : hm.L(48.0f);
                lm0Var3.d = L;
                lm0Var3.e = L;
                lm0Var3.k = true;
                this.e = 0;
            } else {
                lm0 lm0Var4 = new lm0(k15Var, k15Var, k15Var);
                this.c = lm0Var4;
                lm0Var4.j = this.glassEngine;
                int L2 = ga6.e(262144) ? hm.L(8.0f) : hm.L(48.0f);
                lm0Var4.d = L2;
                lm0Var4.e = L2;
                this.e = hm.L(48.0f);
            }
        }
        this.f = chat;
    }

    public static vu8 P0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (do2 do2Var : (do2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), do2.class)) {
            if (do2Var != null) {
                Drawable drawable = do2Var.c;
                if (drawable instanceof vu8) {
                    return (vu8) drawable;
                }
            }
        }
        return null;
    }

    public static void d1(int i, s67 s67Var) {
        if (s67Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = s67Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = s67Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            s67Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = nd6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        s67Var.h5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = hm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            vl1.j();
            spannableStringBuilder.setSpan(vl1.g(hm.L(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final s67 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        s67 s67Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                s67Var = null;
                break;
            }
            s67Var = (s67) arrayList2.get(i);
            if (s67Var != null && s67Var.U == 1 && s67Var.J0 == j) {
                break;
            }
            i++;
        }
        if (s67Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((s67) arrayList.get(0)).k.date;
            } catch (Exception e) {
                fd4.g(e, true);
            }
            s67Var = new s67(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j2));
        s67Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            s67Var.J0 = -1L;
        } else {
            s67Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s67.D5(nd6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new x00(b2)).distinct().map(new cg1(this, b)).filter(new ei(b2)).limit(4L).toArray())), "un1", Y1));
        if (z2 && arrayList.size() > 1) {
            vu8 P0 = P0(s67Var.v);
            if (P0 == null) {
                P0 = new vu8(nd6.M0(z ? 2131750969 : 2131750968, null));
                Typeface o = hm.o();
                io ioVar = P0.a;
                ioVar.x(o);
                ioVar.w(hm.L(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                P0.a.t(nd6.M0(z ? 2131750969 : 2131750968, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), hm.L(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new do2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        s67Var.v = spannableStringBuilder;
        s67 s67Var2 = arrayList.size() > 0 ? (s67) b10.g(1, arrayList) : null;
        if (s67Var2 != null) {
            long j3 = s67Var2.T;
            zj6 zj6Var = this.G0;
            if (!zj6Var.d(j3)) {
                long j4 = s67Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                zj6Var.k(j4, Integer.valueOf(i2));
            }
            s67Var.m1 = ((Integer) zj6Var.f(s67Var2.T)).intValue();
        }
        return s67Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r6.putLong("ban_chat_id", r0.id);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(Bundle bundle, long j) {
        TLRPC.Chat chat = this.f;
        if (!chat.megagroup || this.v0 == null || !de2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (s67.B1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void K0(s67 s67Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(R.string.AppName, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        if (s67Var.D == 3) {
            ieVar.U = nd6.M0(2131747877, null);
        } else {
            ieVar.U = nd6.a0(null, null, 2131747904, s67Var.F0().mime_type);
        }
        showDialog(ieVar);
    }

    public final void L0(boolean z) {
        zs zsVar = this.y;
        if (zsVar == null || this.k0) {
            return;
        }
        int K0 = zsVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            X0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (iu6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (iu6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M0(View view, float f, float f2) {
        Integer num;
        Integer num2;
        char c;
        boolean z;
        String str;
        Integer num3;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        Integer num4;
        String str2;
        TLRPC.Message message;
        TLRPC.User Y1;
        wg1 wg1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        s67 messageObject = view instanceof bd2 ? ((bd2) view).getMessageObject() : view instanceof dm1 ? ((dm1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.e1() != 0) {
                    c = 1;
                }
            } else {
                if (s67.Q4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.s4() || messageObject.J2()) {
                    num = 5;
                    TLRPC.InputStickerSet j1 = s67.j1(messageObject.k);
                    if (j1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (j1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.g4()) {
                        if (messageObject.g4()) {
                            boolean z2 = f21.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.F3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.I3() || s67.K4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            ad4 fileLoader = wg1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (ad4.M(message2, false, true).exists()) {
                                z = true;
                            }
                        }
                        if (z) {
                            if (messageObject.F0() != null && (str = messageObject.F0().mime_type) != null) {
                                if (messageObject.I0().toLowerCase().endsWith("attheme")) {
                                    num2 = 10;
                                    c = '\n';
                                } else if (str.endsWith("/xml")) {
                                    num2 = 10;
                                    c = 5;
                                } else if (str.endsWith("/png") || str.endsWith("/jpg") || str.endsWith("/jpeg")) {
                                    num2 = 10;
                                    c = 6;
                                }
                            }
                            num2 = 10;
                            c = 4;
                        }
                    }
                    if (messageObject.D != 12) {
                    }
                }
                num2 = 10;
                c = 2;
            }
            wg1Var.Z = messageObject;
            if (wg1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            s67 s67Var = messageObject;
            TLRPC.Chat chat = wg1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        wu5 wu5Var = new wu5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().O0(chat.id), null, this, chat.id, false, de2.V(chat));
                        wu5Var.e2 = false;
                        wu5Var.show();
                        return true;
                    }
                }
                wg1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != wg1Var.getMessagesController().M3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof dm1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = wg1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(wg1Var.getThemedColor(brb.xj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, hm.L(10.0f), hm.L(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) nd6.M0(2131750928, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) nd6.M0(2131752460, null));
                        spannableStringBuilder.setSpan(new a41(wg1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        v31 I = d41.b0(wg1Var).I(R.raw.msg_antispam, nd6.M0(2131752403, null), hm.G2(nd6.M0(2131752404, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    b10.s(null, 2131745914, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            s67 s67Var2 = wg1Var.Z;
            if (s67Var2.D == 0 || s67Var2.z != null) {
                b10.t(null, 2131751700, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = wg1Var.Z.L1;
                if (tL_channelAdminLogEvent3 != null) {
                    TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction2 = tL_channelAdminLogEvent3.action;
                    if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeStickerSet) {
                        TLRPC.TL_channelAdminLogEventActionChangeStickerSet tL_channelAdminLogEventActionChangeStickerSet = (TLRPC.TL_channelAdminLogEventActionChangeStickerSet) channelAdminLogEventAction2;
                        TLRPC.InputStickerSet inputStickerSet = tL_channelAdminLogEventActionChangeStickerSet.new_stickerset;
                        if (inputStickerSet == null || (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                            inputStickerSet = tL_channelAdminLogEventActionChangeStickerSet.prev_stickerset;
                        }
                        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
                        if (inputStickerSet2 != null) {
                            showDialog(new p7b(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        gf5 gf5Var = new gf5(chat.id, 0);
                        TLRPC.ChatFull O0 = wg1Var.getMessagesController().O0(chat.id);
                        if (O0 != null) {
                            gf5Var.j0(O0);
                            wg1Var.presentFragment(gf5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && de2.y(13, chat)) {
                        gk2 gk2Var = new gk2(wg1Var.getParentActivity(), chat);
                        gk2Var.v1 = new gg1(wg1Var);
                        wg1Var.showDialog(gk2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = wg1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && s67.M3(messageMedia.webpage.document)) {
                    b10.t(null, 2131745626, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    b10.s(null, 2131754178, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(nd6.M0(2131745627, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(nd6.M0(2131745155, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        b10.s(null, 2131754176, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(nd6.M0(2131745627, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(nd6.M0(2131745155, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        b10.t(null, 2131745625, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(nd6.M0(2131745627, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(nd6.M0(2131745155, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = wg1Var.Z.k;
                        if (s67.n1(message3) == null || !s67.E3(s67.n1(message3).document)) {
                            arrayList.add(nd6.M0(2131754362, null));
                        } else {
                            arrayList.add(nd6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = wg1Var.Z.k.media.user_id;
                        TLRPC.User Y12 = j != 0 ? ye7.t1(wg1Var.currentAccount).Y1(Long.valueOf(j)) : null;
                        if (Y12 != null && Y12.id != aec.h(wg1Var.currentAccount).e() && rw2.r(wg1Var.currentAccount).g0.get(Long.valueOf(Y12.id)) == null) {
                            b10.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(wg1Var.Z.k.media.phone_number)) {
                            b10.t(null, 2131751700, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(nd6.M0(2131752583, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (s67.K4(wg1Var.Z.k)) {
                b10.t(null, 2131745625, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(nd6.M0(2131745155, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (wg1Var.Z.I3()) {
                    b10.t(null, 2131745607, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(nd6.M0(2131745155, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (wg1Var.Z.F0() != null) {
                        if (s67.M3(wg1Var.Z.F0())) {
                            str2 = null;
                            b10.t(null, 2131745626, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        b10.t(str2, 2131745627, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(nd6.M0(2131745155, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        b10.t(null, 2131745625, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            dg1 dg1Var = new dg1(wg1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (de2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = s67Var.k) != null && message.from_id != null && (Y1 = wg1Var.getMessagesController().Y1(Long.valueOf(wg1Var.Z.k.from_id.user_id))) != null && !nec.D(Y1)) {
                    wg1Var.getMessagesController().L0(chat, Y1, new hv0(wg1Var, arrayList, arrayList3, arrayList2, dg1Var, (byte) 2));
                    return true;
                }
            }
            dg1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        wg1Var.Z = messageObject;
        if (wg1Var.getParentActivity() != null) {
        }
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            zd zdVar = new zd((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = zdVar;
            zdVar.setOutlineProvider(new yj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            jy jyVar = new jy(getParentActivity());
            this.f0 = jyVar;
            jyVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, dve.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, dve.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            ug1 ug1Var = this.Y;
            zd zdVar2 = this.e0;
            int i = hm.u;
            ug1Var.addView(zdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        ArrayList arrayList;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.F0.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList4 = this.p0;
            if (i >= arrayList4.size()) {
                ArrayList arrayList5 = this.q0;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                return;
            }
            s67 s67Var = (s67) arrayList4.get(i);
            long j = (s67Var == null || (tL_channelAdminLogEvent2 = s67Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (s67Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                s67Var.m1 = i2;
            }
            int i3 = i + 1;
            s67 s67Var2 = i3 < arrayList4.size() ? (s67) arrayList4.get(i3) : null;
            long j2 = (s67Var2 == null || (tL_channelAdminLogEvent = s67Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(s67Var);
            } else {
                arrayList2.add(s67Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = s67Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((s67) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((s67) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    s67 s67Var3 = (s67) b10.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(s67Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            d1(0, (s67) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        d1(arrayList3.size() - 1, s67Var3);
                        arrayList2.add(s67Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = s67Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        s67Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = s67Var.T;
                    s67 I0 = I0(j3, s67Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(I0);
                }
                if (!arrayList6.isEmpty()) {
                    s67 s67Var4 = (s67) b10.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(I0(s67Var4.T, s67Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void Q0(boolean z) {
        if (this.N.getTag() == null || this.Q) {
            return;
        }
        if (!this.T || this.R) {
            this.N.setTag(null);
            if (!z) {
                AnimatorSet animatorSet = this.S;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.S = null;
                }
                this.N.setAlpha(0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.S = animatorSet2;
            animatorSet2.setDuration(150L);
            this.S.playTogether(ObjectAnimator.ofFloat(this.N, "alpha", 0.0f));
            this.S.addListener(new c91((Object) this, (byte) 4));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void R0(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.d) == null) {
            return;
        }
        if (nwd.a(i, 4)) {
            y05 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            as3Var.h(e);
        }
        ug1 ug1Var = this.Y;
        Objects.requireNonNull(ug1Var);
        as3Var.e(new ms0(ug1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, s67] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(int i, ArrayList arrayList, Integer num) {
        TLRPC.Chat N0;
        File file;
        TLRPC.User Y1;
        if (this.Z == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        ig1 ig1Var = this.H0;
        if (ig1Var != null) {
            ig1Var.dismiss();
        }
        s67 s67Var = this.Z;
        if (s67Var != null) {
            ?? r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            if (intValue != 3) {
                if (intValue == 4) {
                    String str = s67Var.k.attachPath;
                    if (str != null && str.length() > 0 && !bq1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        ad4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = ad4.M(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || f21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.g0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = s67Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        ad4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File M = ad4.M(message2, false, true);
                        if (M.exists()) {
                            file = M;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            zs zsVar = this.y;
                            if (zsVar != null) {
                                if (zsVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    e99 e99Var = (e99) this.w.L(K0);
                                    if (e99Var != null) {
                                        this.j0 = e99Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            arb u = brb.u(file, this.Z.I0(), null, true);
                            if (u != null) {
                                presentFragment(new stb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = nd6.M0(R.string.AppName, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131748922, null);
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                showDialog(ieVar);
                            }
                        } else if (nd6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = nd6.M0(R.string.AppName, null);
                            ie ieVar2 = alertDialog$Builder2.a;
                            ieVar2.S = M02;
                            ieVar2.U = nd6.M0(2131748923, null);
                            alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                            showDialog(ieVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = s67Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !bq1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        ad4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = ad4.M(message3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.Z.F0().mime_type);
                    if (Build.VERSION.SDK_INT >= 24) {
                        try {
                            Activity parentActivity = getParentActivity();
                            a.d();
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", new File(str3)));
                            intent.setFlags(1);
                        } catch (Exception unused) {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
                        }
                    } else {
                        intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
                    }
                    try {
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, nd6.M0(2131745155, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new p7b(getParentActivity(), this, s67.j1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !f21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String B = ad4.B(this.Z.F0());
                                if (TextUtils.isEmpty(B)) {
                                    B = this.Z.S0();
                                }
                                String str4 = B;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !bq1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    ad4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = ad4.M(message4, false, true).toString();
                                }
                                MediaController.g0(str5, getParentActivity(), this.Z.I3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            ye7.t1(this.currentAccount).F4(this.Z, s67Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new hv2(bundle));
                                    break;
                                case 16:
                                    hm.g(s67Var.k.media.phone_number);
                                    d41.b0(this).i(nd6.M0(2131746990, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User Y12 = getMessagesController().Y1(Long.valueOf(fh3.n(this.a0.peer)));
                                                TLRPC.ChannelParticipant channelParticipant = this.a0;
                                                if (channelParticipant.banned_rights == null) {
                                                    channelParticipant.banned_rights = new TLRPC.TL_chatBannedRights();
                                                }
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.a0.banned_rights;
                                                tL_chatBannedRights.send_plain = true;
                                                tL_chatBannedRights.send_messages = true;
                                                tL_chatBannedRights.send_media = true;
                                                tL_chatBannedRights.send_stickers = true;
                                                tL_chatBannedRights.send_gifs = true;
                                                tL_chatBannedRights.send_games = true;
                                                tL_chatBannedRights.send_inline = true;
                                                tL_chatBannedRights.send_polls = true;
                                                tL_chatBannedRights.send_photos = true;
                                                tL_chatBannedRights.send_videos = true;
                                                tL_chatBannedRights.send_roundvideos = true;
                                                tL_chatBannedRights.send_audios = true;
                                                tL_chatBannedRights.send_voices = true;
                                                tL_chatBannedRights.send_docs = true;
                                                tL_chatBannedRights.send_reactions = true;
                                                getMessagesController().b5(chat.id, Y12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new z31(this, Y12, (byte) 19));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().i1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.Z.L1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new ag1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().n1(this.Z.k.from_id), false, new eg1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && d41.a(this) && (Y1 = getMessagesController().Y1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                d41.D(this, Y1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = s67Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !bq1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        ad4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = ad4.M(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || f21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.g0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long Z0 = s67Var.Z0();
                if (0 != Z0) {
                    if (Z0 > 0) {
                        TLRPC.User Y13 = ye7.t1(this.currentAccount).Y1(Long.valueOf(Z0));
                        if (Y13 != null) {
                            spannableStringBuilder.append((CharSequence) rw2.m(0, Y13.first_name, Y13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (Z0 < 0 && (N0 = ye7.t1(this.currentAccount).N0(Long.valueOf(-Z0))) != null) {
                        spannableStringBuilder.append((CharSequence) N0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(s67Var.v)) {
                    spannableStringBuilder.append((CharSequence) s67Var.k.message);
                } else {
                    spannableStringBuilder.append(s67Var.v);
                }
                hm.g(spannableStringBuilder);
                d41.b0(this).i(nd6.M0(2131748311, null)).j();
            }
            this.Z = r8;
            this.a0 = r8;
        }
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(hm.L(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        asb.h(brb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), dve.o(-1, 8));
            } else {
                a8 a8Var = new a8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                a8Var.setMinimumWidth(hm.L(200.0f));
                a8Var.j((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    a8Var.d(getThemedColor(brb.q7), getThemedColor(brb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8Var.setOnClickListener(new jg((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        hg1 hg1Var = new hg1(this, this.Y.getContext(), (byte) 0);
        hg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        hg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ig1 ig1Var = new ig1(this, hg1Var);
        this.H0 = ig1Var;
        ig1Var.e = true;
        ig1Var.c = (short) 220;
        ig1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        hg1Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - hg1Var.getMeasuredWidth()) + rect.left) - hm.L(28.0f);
        if (left < hm.L(6.0f)) {
            left = hm.L(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - hm.L(6.0f)) - hg1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - hm.L(6.0f)) - hg1Var.getMeasuredWidth();
        }
        if (hm.O1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int L = hm.L(48.0f) + hg1Var.getMeasuredHeight();
        int Q = this.Y.Q();
        if (Q > hm.L(20.0f)) {
            height += Q;
        }
        if (L < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((L - rect.top) - rect.bottom > hm.L(240.0f)) {
                i += hm.L(240.0f) - L;
            }
            if (i < this.w.getY() + hm.L(24.0f)) {
                i = (int) (this.w.getY() + hm.L(24.0f));
            } else {
                int i3 = height - L;
                if (i > i3 - hm.L(8.0f)) {
                    i = i3 - hm.L(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : hm.m;
        }
        hg1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull O0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (O0 = getMessagesController().O0(chat.id)) != null && O0.antispam) {
                jg1 jg1Var = new jg1();
                jg1Var.user_id = getMessagesController().M3;
                jg1Var.peer = getMessagesController().z1(jg1Var.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().Y1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new ag1(this, (byte) 1));
                }
                this.v0.add(0, jg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof jb) {
                ((jb) dialog).a1(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        s67 s67Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        ye7.t1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ye7.t1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            b = 1;
            if (i2 >= tL_channels_adminLogResults.events.size()) {
                break;
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            zj6 zj6Var = this.m0;
            if (zj6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                s67 s67Var2 = new s67(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (s67Var2.U >= 0) {
                    zj6Var.k(tL_channelAdminLogEvent.id, s67Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            s67 s67Var3 = (s67) arrayList.get(size);
            if (s67Var3 != null && s67Var3.U != 0 && s67Var3.L1() >= 0) {
                this.n0.k(s67Var3.L1(), s67Var3);
            }
            if (s67Var3 != null && (message = s67Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            s67Var = null;
                            break;
                        }
                        if (size != i3) {
                            s67Var = (s67) arrayList.get(i3);
                            if (s67Var.U != 1 && s67Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (s67Var != null) {
                        s67Var3.C = s67Var;
                    }
                }
                arrayList2.add(s67Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            iu6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new eg1(this, b), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        hm.T3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        tg1 tg1Var = this.F;
        if (tg1Var != null) {
            tg1Var.f();
        }
        r7 r7Var = this.O;
        if (r7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        ye7.t1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ye7.t1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            zj6 zj6Var = this.m0;
            if (zj6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                s67 s67Var = new s67(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (s67Var.U >= 0 && (((tL_channelAdminLogEvent = s67Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !zj6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, s67Var);
                    zj6Var.k(tL_channelAdminLogEvent2.id, s67Var);
                    z = true;
                }
            }
        }
        if (this.F == null || !z) {
            return;
        }
        O0();
        this.F.f();
    }

    public final void X0(boolean z) {
        tg1 tg1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                hm.T3(frameLayout, true, 0.3f, true, true);
                this.I.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.m0.b();
            arrayList.clear();
            this.o0.clear();
            O0();
        }
        this.t0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ye7.j1(this.f);
        tL_channels_getAdminLog.q = this.x0;
        tL_channels_getAdminLog.limit = 50;
        if (z || arrayList.isEmpty()) {
            tL_channels_getAdminLog.max_id = 0L;
        } else {
            tL_channels_getAdminLog.max_id = this.P;
        }
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.y0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tL_channels_getAdminLog.admins.add(ye7.t1(this.currentAccount).r1((TLRPC.User) this.y0.n(i)));
            }
        }
        g1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ag1(this, (byte) 3));
        if (!z || (tg1Var = this.F) == null) {
            return;
        }
        tg1Var.f();
    }

    public final void Y0() {
        if (this.w == null || this.p0.isEmpty()) {
            return;
        }
        this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    public final void Z0() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ye7.j1(this.f);
        tL_channels_getAdminLog.q = this.x0;
        tL_channels_getAdminLog.limit = 10;
        tL_channels_getAdminLog.max_id = 0L;
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        byte b = 0;
        if (this.y0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tL_channels_getAdminLog.admins.add(ye7.t1(this.currentAccount).r1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ag1(this, b));
    }

    public final void a1(boolean z) {
        fv fvVar = this.w;
        if (fvVar == null || this.y == null || fvVar.getChildCount() <= 0) {
            return;
        }
        int i = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : TLObject.FLAG_31;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
            View childAt = this.w.getChildAt(i3);
            this.w.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                int top = childAt.getTop();
                if (z) {
                    if (top >= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = S;
                } else {
                    if (top <= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = S;
                }
            }
        }
        if (view != null) {
            this.N0 = view instanceof bd2 ? ((bd2) view).getMessageObject().T : view instanceof dm1 ? ((dm1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.wf));
        hashSet.add(Integer.valueOf(brb.vf));
        hashSet.add(Integer.valueOf(brb.Gc));
        hashSet.add(Integer.valueOf(brb.hf));
        hashSet.add(Integer.valueOf(brb.Ic));
        hashSet.add(Integer.valueOf(brb.Hc));
        hashSet.add(Integer.valueOf(brb.kf));
        hashSet.add(Integer.valueOf(brb.jf));
        hashSet.add(Integer.valueOf(brb.md));
        hashSet.add(Integer.valueOf(brb.af));
        hashSet.add(Integer.valueOf(brb.ld));
        hashSet.add(Integer.valueOf(brb.Ze));
        hashSet.add(Integer.valueOf(brb.Hb));
        hashSet.add(Integer.valueOf(brb.Fc));
        hashSet.add(Integer.valueOf(brb.Gb));
        hashSet.add(Integer.valueOf(brb.Ec));
        hashSet.add(Integer.valueOf(brb.Rb));
        hashSet.add(Integer.valueOf(brb.Ld));
        hashSet.add(Integer.valueOf(brb.Be));
        hashSet.add(Integer.valueOf(brb.Cc));
        hashSet.add(Integer.valueOf(brb.Ae));
        hashSet.add(Integer.valueOf(brb.Bc));
        hashSet.add(Integer.valueOf(brb.ze));
        hashSet.add(Integer.valueOf(brb.Ac));
        hashSet.add(Integer.valueOf(brb.ye));
        hashSet.add(Integer.valueOf(brb.zc));
        hashSet.add(Integer.valueOf(brb.xe));
        hashSet.add(Integer.valueOf(brb.yc));
        hashSet.add(Integer.valueOf(brb.we));
        hashSet.add(Integer.valueOf(brb.xc));
        hashSet.add(Integer.valueOf(brb.ve));
        hashSet.add(Integer.valueOf(brb.wc));
        hashSet.add(Integer.valueOf(brb.ue));
        hashSet.add(Integer.valueOf(brb.vc));
        hashSet.add(Integer.valueOf(brb.te));
        hashSet.add(Integer.valueOf(brb.uc));
        hashSet.add(Integer.valueOf(brb.se));
        hashSet.add(Integer.valueOf(brb.tc));
        hashSet.add(Integer.valueOf(brb.re));
        hashSet.add(Integer.valueOf(brb.sc));
        hashSet.add(Integer.valueOf(brb.qe));
        hashSet.add(Integer.valueOf(brb.rc));
        hashSet.add(Integer.valueOf(brb.pe));
        hashSet.add(Integer.valueOf(brb.qc));
        hashSet.add(Integer.valueOf(brb.me));
        hashSet.add(Integer.valueOf(brb.oe));
        hashSet.add(Integer.valueOf(brb.ne));
        hashSet.add(Integer.valueOf(brb.le));
        hashSet.add(Integer.valueOf(brb.mc));
        hashSet.add(Integer.valueOf(brb.ke));
        hashSet.add(Integer.valueOf(brb.lc));
        hashSet.add(Integer.valueOf(brb.je));
        hashSet.add(Integer.valueOf(brb.kc));
        hashSet.add(Integer.valueOf(brb.ie));
        hashSet.add(Integer.valueOf(brb.cc));
        hashSet.add(Integer.valueOf(brb.ge));
        hashSet.add(Integer.valueOf(brb.ec));
        hashSet.add(Integer.valueOf(brb.fe));
        hashSet.add(Integer.valueOf(brb.jc));
        hashSet.add(Integer.valueOf(brb.ee));
        hashSet.add(Integer.valueOf(brb.be));
        hashSet.add(Integer.valueOf(brb.ic));
        hashSet.add(Integer.valueOf(brb.ae));
        hashSet.add(Integer.valueOf(brb.hc));
        hashSet.add(Integer.valueOf(brb.Zd));
        hashSet.add(Integer.valueOf(brb.Yd));
        hashSet.add(Integer.valueOf(brb.Yb));
        hashSet.add(Integer.valueOf(brb.Ud));
        hashSet.add(Integer.valueOf(brb.Xb));
        hashSet.add(Integer.valueOf(brb.Td));
        hashSet.add(Integer.valueOf(brb.Sd));
        hashSet.add(Integer.valueOf(brb.Wb));
        hashSet.add(Integer.valueOf(brb.Rd));
        hashSet.add(Integer.valueOf(brb.Vb));
        hashSet.add(Integer.valueOf(brb.Qd));
        hashSet.add(Integer.valueOf(brb.Ub));
        hashSet.add(Integer.valueOf(brb.Pd));
        hashSet.add(Integer.valueOf(brb.Od));
        hashSet.add(Integer.valueOf(brb.Md));
        hashSet.add(Integer.valueOf(brb.Id));
        hashSet.add(Integer.valueOf(brb.Qb));
        hashSet.add(Integer.valueOf(brb.Hd));
        hashSet.add(Integer.valueOf(brb.Pb));
        hashSet.add(Integer.valueOf(brb.Fd));
        hashSet.add(Integer.valueOf(brb.Ed));
        hashSet.add(Integer.valueOf(brb.Dd));
        hashSet.add(Integer.valueOf(brb.Cd));
        hashSet.add(Integer.valueOf(brb.Ob));
        hashSet.add(Integer.valueOf(brb.Bd));
        hashSet.add(Integer.valueOf(brb.Ad));
        hashSet.add(Integer.valueOf(brb.zd));
        hashSet.add(Integer.valueOf(brb.xd));
        hashSet.add(Integer.valueOf(brb.wd));
        hashSet.add(Integer.valueOf(brb.qa));
        hashSet.add(Integer.valueOf(brb.r7));
        hashSet.add(Integer.valueOf(brb.zb));
        hashSet.add(Integer.valueOf(brb.vd));
        hashSet.add(Integer.valueOf(brb.ud));
        hashSet.add(Integer.valueOf(brb.Nb));
        hashSet.add(Integer.valueOf(brb.Mb));
        hashSet.add(Integer.valueOf(brb.td));
        hashSet.add(Integer.valueOf(brb.sd));
        hashSet.add(Integer.valueOf(brb.rd));
        hashSet.add(Integer.valueOf(brb.Lb));
        hashSet.add(Integer.valueOf(brb.Kb));
        hashSet.add(Integer.valueOf(brb.qd));
        hashSet.add(Integer.valueOf(brb.pd));
        hashSet.add(Integer.valueOf(brb.od));
        hashSet.add(Integer.valueOf(brb.Jb));
        hashSet.add(Integer.valueOf(brb.Ib));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Yc));
        hashSet.add(Integer.valueOf(brb.Xc));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.Vc));
        hashSet.add(Integer.valueOf(brb.dd));
        hashSet.add(Integer.valueOf(brb.cd));
        hashSet.add(Integer.valueOf(brb.bd));
        hashSet.add(Integer.valueOf(brb.ad));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.wb));
        hashSet.add(Integer.valueOf(brb.vb));
        hashSet.add(Integer.valueOf(brb.ub));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.o8));
        hashSet.add(Integer.valueOf(brb.n8));
        hashSet.add(Integer.valueOf(brb.m8));
        hashSet.add(Integer.valueOf(brb.l8));
        hashSet.add(Integer.valueOf(brb.k8));
        hashSet.add(Integer.valueOf(brb.j8));
        hashSet.add(Integer.valueOf(brb.i8));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.B8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final int b1(s67 s67Var) {
        bd2 bd2Var = this.K0;
        if (bd2Var != null) {
            bd2Var.ud = 0;
            bd2Var.vd = null;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[LOOP:1: B:31:0x0096->B:42:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(s67 s67Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        s67 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                tg1 tg1Var = this.F;
                int i3 = tg1Var.f;
                if (K0 >= i3 && K0 < tg1Var.h) {
                    s67 s67Var2 = (s67) arrayList.get(K0 - i3);
                    if (s67Var2.U != 1 && s67Var2.L1() != 0 && !s67Var2.q4()) {
                        i2 = K0 - this.F.f;
                        i = (s67Var2.L1() < s67Var.L1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(s67Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            eg1 eg1Var = this.J0;
                            if (eg1Var != null) {
                                hm.r(eg1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = s67Var.L1();
                            int indexOf2 = arrayList.indexOf(s67Var) + this.F.f;
                            i1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof bd2) {
                                    s67 messageObject2 = ((bd2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.L1() == s67Var.L1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        b1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-hm.L(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.y0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof dm1) && (messageObject = ((dm1) childAt).getMessageObject()) != null && messageObject.L1() == s67Var.L1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        z = true;
                                    }
                                    if (z) {
                                    }
                                }
                            }
                            if (z) {
                                return;
                            }
                            if (getParentActivity() == null) {
                                r0 = 0;
                            } else {
                                bd2 bd2Var = this.K0;
                                if (bd2Var == null) {
                                    bd2Var = new bd2(getParentActivity(), this.currentAccount);
                                    this.K0 = bd2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                bd2Var.f6 = chat != null;
                                bd2Var.k6 = de2.T(chat) && chat.megagroup;
                                r0 = this.K0.r0(s67Var, null, false);
                            }
                            int max = Math.max(-hm.L(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            b1(s67Var);
                            vg1 vg1Var = this.M0;
                            vg1Var.a = s67Var;
                            vg1Var.e = max;
                            ey6 ey6Var = this.E;
                            ey6Var.b = i;
                            vg1Var.b = indexOf2;
                            vg1Var.d = max;
                            vg1Var.c = false;
                            ey6Var.m(indexOf2, max, false, false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        this.E.b = i;
        indexOf = arrayList.indexOf(s67Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new bd2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        brb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!hm.O1());
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        i92 i92Var = new i92(context, null, false, null);
        this.J = i92Var;
        nt1 nt1Var = i92Var.h;
        if (nt1Var != null) {
            nt1Var.setTextSizePx(hm.L(17.5f));
        }
        nt1 nt1Var2 = i92Var.r;
        if (nt1Var2 != null) {
            nt1Var2.setTextSizePx(hm.L(13.5f));
        }
        i92Var.m0 = true;
        this.J.setOccupyStatusBar(!hm.O1());
        this.actionBar.addView(this.J, 0, dve.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.u().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q20(this, b2);
        this.O = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        i92 i92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        i92Var2.setTitle(chat.title);
        this.J.setSubtitle(nd6.M0(2131751007, null));
        this.J.setChatAvatar(chat);
        mg1 mg1Var = new mg1(this, context);
        this.fragmentView = mg1Var;
        this.Y = mg1Var;
        mg1Var.setOccupyStatusBar(!hm.O1());
        this.Y.U(brb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        qm0 o = swd.o(this.resourceProvider);
        lm0 lm0Var = this.c;
        aVar.Q(lm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, dve.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new qqb(this.M, this.Y, hm.L(12.0f), brb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, dve.t(54, 54, 17, 16, 20, 16, -4));
        byte b3 = 14;
        xb xbVar = new xb(context, b3);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = brb.Zc;
        asb.X(xbVar2, i2, null);
        this.M.setPadding(hm.L(8.0f), hm.L(5.0f), hm.L(8.0f), hm.L(5.0f));
        this.K.addView(this.M, dve.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, dve.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        fv fvVar = new fv((byte) 5, context, (Object) this);
        this.w = fvVar;
        fvVar.setOnItemClickListener(new rk6(this, b3));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        fv fvVar2 = this.w;
        tg1 tg1Var = new tg1(this, context);
        this.F = tg1Var;
        fvVar2.setAdapter(tg1Var);
        this.w.setClipToPadding(false);
        fv fvVar3 = this.w;
        int i3 = hm.m;
        int i4 = this.e;
        fvVar3.setPadding(0, hm.L(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, hm.L(60.0f) + i4 + hm.n);
        fv fvVar4 = this.w;
        ng1 ng1Var = new ng1(this, this.w, this.resourceProvider);
        this.E0 = ng1Var;
        fvVar4.setItemAnimator(ng1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        zs zsVar = new zs(this);
        this.y = zsVar;
        zsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        ey6 ey6Var = new ey6(this.w, this.y);
        this.E = ey6Var;
        ey6Var.n = new bg1(this);
        ey6Var.r = this.M0;
        this.Y.addView(this.w, dve.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        i02 i02Var = new i02(context);
        this.X = i02Var;
        i02Var.setup(this.b);
        this.X.setFadeZoneTop(hm.L(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.m);
        this.X.setFadeHeightTop(hm.L(60.0f));
        this.X.setFadeZoneBottom(hm.L(7.0f) + hm.L(44.0f) + hm.L(9.0f) + hm.n);
        this.X.setFadeHeightBottom(hm.L(60.0f));
        this.Y.addView(this.X, dve.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, dve.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new qqb(this.r, this.Y, hm.L(18.0f), brb.f2));
        this.n.addView(this.r, dve.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(hm.L(28.0f));
        this.s.setProgressColor(brb.w0(null, i2, false));
        this.n.addView(this.s, dve.e(32, 32, 17));
        dm1 dm1Var = new dm1(context);
        this.N = dm1Var;
        dm1Var.setAlpha(0.0f);
        final byte b4 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, dve.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        wqb wqbVar = this.resourceProvider;
        fw1 fw1Var = new fw1(context, wqbVar, swd.b(wqbVar), lm0Var);
        this.H = fw1Var;
        fw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-hm.n);
        this.H.c(4, true, false);
        fw1 fw1Var2 = this.H;
        jm0 c = fw1Var2.n.c(fw1Var2, null, false);
        c.q(fw1Var2.r);
        um8.r(c, hm.L(22.0f), 6.0f);
        fw1Var2.w = c;
        this.Y.addView(this.H, dve.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: fg1
            public final /* synthetic */ wg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b;
                wg1 wg1Var = this.b;
                switch (b5) {
                    case 0:
                        if (wg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(wg1Var, wg1Var.w0, wg1Var.y0, wg1Var.f.megagroup);
                            jbVar.a1(wg1Var.v0);
                            jbVar.b2 = new bg1(wg1Var);
                            wg1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        boolean z = wg1Var.f.megagroup;
                        ie ieVar = alertDialog$Builder.a;
                        if (z) {
                            ieVar.U = hm.S2(nd6.M0(2131750910, null));
                        } else {
                            ieVar.U = hm.S2(nd6.M0(2131750909, null));
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.S = nd6.M0(2131750908, null);
                        wg1Var.showDialog(ieVar);
                        break;
                    default:
                        if (wg1Var.getParentActivity() != null) {
                            hm.t1(wg1Var.O.getSearchField());
                            wg1Var.showDialog((my0) jk.o(wg1Var.getParentActivity(), new zf1(wg1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(hm.o());
        asb.X(this.G, brb.sf, null);
        this.G.setText(nd6.M0(2131745679, null));
        this.G.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
        this.H.getContainer().addView(this.G, dve.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: fg1
            public final /* synthetic */ wg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b2;
                wg1 wg1Var = this.b;
                switch (b5) {
                    case 0:
                        if (wg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(wg1Var, wg1Var.w0, wg1Var.y0, wg1Var.f.megagroup);
                            jbVar.a1(wg1Var.v0);
                            jbVar.b2 = new bg1(wg1Var);
                            wg1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        boolean z = wg1Var.f.megagroup;
                        ie ieVar = alertDialog$Builder.a;
                        if (z) {
                            ieVar.U = hm.S2(nd6.M0(2131750910, null));
                        } else {
                            ieVar.U = hm.S2(nd6.M0(2131750909, null));
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.S = nd6.M0(2131750908, null);
                        wg1Var.showDialog(ieVar);
                        break;
                    default:
                        if (wg1Var.getParentActivity() != null) {
                            hm.t1(wg1Var.O.getSearchField());
                            wg1Var.showDialog((my0) jk.o(wg1Var.getParentActivity(), new zf1(wg1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.b0.setVisibility(4);
        this.b0.setFocusable(true);
        this.b0.setFocusableInTouchMode(true);
        this.b0.setClickable(true);
        this.b0.setPadding(0, hm.L(3.0f), 0, 0);
        this.Y.addView(this.b0, dve.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        asb.s(this.c0, brb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, dve.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: fg1
            public final /* synthetic */ wg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b4;
                wg1 wg1Var = this.b;
                switch (b5) {
                    case 0:
                        if (wg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(wg1Var, wg1Var.w0, wg1Var.y0, wg1Var.f.megagroup);
                            jbVar.a1(wg1Var.v0);
                            jbVar.b2 = new bg1(wg1Var);
                            wg1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        boolean z = wg1Var.f.megagroup;
                        ie ieVar = alertDialog$Builder.a;
                        if (z) {
                            ieVar.U = hm.S2(nd6.M0(2131750910, null));
                        } else {
                            ieVar.U = hm.S2(nd6.M0(2131750909, null));
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.S = nd6.M0(2131750908, null);
                        wg1Var.showDialog(ieVar);
                        break;
                    default:
                        if (wg1Var.getParentActivity() != null) {
                            hm.t1(wg1Var.O.getSearchField());
                            wg1Var.showDialog((my0) jk.o(wg1Var.getParentActivity(), new zf1(wg1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        yoa yoaVar = new yoa(context);
        this.d0 = yoaVar;
        asb.W(yoaVar, brb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(hm.o());
        this.b0.addView(this.d0, dve.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            hm.T3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            hm.T3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        fv fvVar5 = this.w;
        fvVar5.X1 = true;
        fvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(hm.L(51.0f));
        this.Y.addView(this.x, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bd2 bd2Var;
        s67 messageObject;
        bd2 bd2Var2;
        s67 messageObject2;
        bd2 bd2Var3;
        s67 messageObject3;
        boolean z;
        if (i == op7.l4) {
            fv fvVar = this.w;
            if (fvVar != null) {
                fvVar.j1();
                return;
            }
            return;
        }
        if (i != op7.h2) {
            if (i == op7.f2 || i == op7.g2) {
                fv fvVar2 = this.w;
                if (fvVar2 != null) {
                    int childCount = fvVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null) {
                            if (s67.Q4(messageObject.k) || messageObject.I3()) {
                                bd2Var.R3(false, true, false);
                            } else if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                bd2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != op7.e2) {
                if (i != op7.C4 || this.fragmentView == null) {
                    return;
                }
                this.Y.U(brb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.j1();
                return;
            }
            Integer num = (Integer) objArr[0];
            fv fvVar3 = this.w;
            if (fvVar3 != null) {
                int childCount2 = fvVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof bd2) && (messageObject2 = (bd2Var2 = (bd2) childAt2).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                        s67 s67Var = MediaController.z().v0;
                        if (s67Var != null) {
                            messageObject2.b0 = s67Var.b0;
                            messageObject2.i0 = s67Var.i0;
                            messageObject2.j0 = s67Var.j0;
                            bd2Var2.W3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((s67) objArr[0]).g4()) {
            MediaController.z().s0(N0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof bd2) {
                    bd2 bd2Var4 = (bd2) childAt3;
                    s67 messageObject4 = bd2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                        ImageReceiver photoImage = bd2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(bd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                s67 s67Var2 = MediaController.z().v0;
                if (z) {
                    MediaController.z().m0(true);
                } else {
                    this.e0.setTranslationY((-hm.u) - 100);
                    this.fragmentView.invalidate();
                    if (s67Var2 != null && s67Var2.g4() && (this.W || MediaController.z().I0 != null)) {
                        MediaController.z().m0(false);
                    }
                }
            }
        }
        fv fvVar4 = this.w;
        if (fvVar4 != null) {
            int childCount4 = fvVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof bd2) && (messageObject3 = (bd2Var3 = (bd2) childAt4).getMessageObject()) != null) {
                    if (s67.Q4(messageObject3.k) || messageObject3.I3()) {
                        bd2Var3.R3(false, true, false);
                    } else if (messageObject3.g4()) {
                        bd2Var3.p0(null, false);
                        if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.F5();
                            bd2Var3.invalidate();
                        }
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ye7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull O0 = messagesController.O0(chat.id);
        wu5 wu5Var = new wu5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, O0, hashMap, this, O0.id, false, de2.T(chat));
        wu5Var.d2 = new lg1(this);
        wu5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(hm.L(8.0f), hm.L(3.0f), hm.L(8.0f), hm.L(3.0f));
            this.M.setText(hm.S2(nd6.M0(2131747900, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(hm.L(8.0f), hm.L(3.0f), hm.L(8.0f), hm.L(3.0f));
            this.M.setText(hm.S2(nd6.M0(2131747899, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        boolean z = this.f.megagroup;
        xb xbVar = this.M;
        if (z) {
            SpannableStringBuilder S2 = hm.S2(nd6.M0(2131750945, null));
            f1(S2);
            xbVar.setText(S2);
        } else {
            SpannableStringBuilder S22 = hm.S2(nd6.M0(2131750944, null));
            f1(S22);
            xbVar.setText(S22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ee));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        arrayList.add(new csb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.A8));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Sb));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vd));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zb));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wd));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ac));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.nc));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.pc));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.oc));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.gf));
        arrayList.add(new csb(this.w, 131072, new Class[]{hg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (bsb) null, brb.xf));
        View view = this.r;
        int i = brb.cd;
        arrayList.add(new csb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    public final void h1() {
        fv fvVar = this.w;
        if (fvVar == null) {
            return;
        }
        int childCount = fvVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = false;
        int i2 = Integer.MAX_VALUE;
        boolean z2 = false;
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = this.w.getChildAt(i3);
            if (childAt instanceof jd2) {
                jd2 jd2Var = (jd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                jd2Var.f = y;
                jd2Var.h = backgroundSizeY;
            } else if (childAt instanceof bd2) {
                bd2 bd2Var = (bd2) childAt;
                int top = bd2Var.getTop();
                bd2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = bd2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                bd2Var.D3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - hm.L(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                s67 messageObject = bd2Var.getMessageObject();
                if (this.e0 != null && messageObject.g4() && MediaController.z().H(messageObject)) {
                    ImageReceiver photoImage = bd2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof dm1) {
                dm1 dm1Var = (dm1) childAt;
                dm1Var.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (dm1Var.S()) {
                    dm1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof bd2) || (childAt instanceof dm1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                ng1 ng1Var = this.E0;
                if ((ng1Var == null || (!ng1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof dm1) && ((dm1) childAt).getMessageObject().l0) {
                    if (childAt.getAlpha() != 1.0f) {
                        childAt.setAlpha(1.0f);
                    }
                    if (bottom < i2) {
                        i2 = bottom;
                        view2 = childAt;
                    }
                }
            }
        }
        zd zdVar = this.e0;
        if (zdVar != null) {
            if (z2) {
                MediaController.z().m0(true);
            } else {
                zdVar.setTranslationY((-hm.u) - 100);
                this.fragmentView.invalidate();
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null && s67Var.g4() && this.W) {
                    MediaController.z().m0(false);
                }
            }
        }
        if (view != null) {
            this.N.i0((view instanceof bd2 ? ((bd2) view).getMessageObject() : ((dm1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof bd2) && !(view3 instanceof dm1)) {
            z = true;
        }
        this.R = z;
        if (view2 == null) {
            Q0(true);
            this.N.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.R) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            Q0(!this.R);
        } else {
            if (view2.getAlpha() != 0.0f) {
                view2.setAlpha(0.0f);
            }
            AnimatorSet animatorSet = this.S;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.S = null;
            }
            if (this.N.getTag() == null) {
                this.N.setTag(1);
            }
            if (this.N.getAlpha() != 1.0f) {
                this.N.setAlpha(1.0f);
            }
            this.Q = true;
        }
        int bottom2 = view2.getBottom() - this.w.getPaddingTop();
        if (bottom2 <= this.N.getMeasuredHeight() || bottom2 >= (this.N.getMeasuredHeight() << 1)) {
            this.N.setTranslationY(0.0f);
        } else {
            this.N.setTranslationY(((-r0.getMeasuredHeight()) << 1) + bottom2);
        }
    }

    public final void i1() {
        fv fvVar = this.w;
        if (fvVar != null) {
            int childCount = fvVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    s67 messageObject = bd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.z()) {
                            bd2Var.setDrawSelectionBackground(false);
                            bd2Var.m3(false, true);
                            bd2Var.o3(false, false, true);
                        }
                        bd2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            eg1 eg1Var = this.J0;
                            if (eg1Var != null) {
                                hm.r(eg1Var);
                            }
                            eg1 eg1Var2 = new eg1(this, b);
                            this.J0 = eg1Var2;
                            hm.d3(eg1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            bd2Var.v3(null);
                        } else {
                            bd2Var.v3(this.x0);
                        }
                        bd2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof dm1) {
                    dm1 dm1Var = (dm1) childAt;
                    dm1Var.setMessageObject(dm1Var.getMessageObject());
                    dm1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        op7.e().b(this, op7.l4);
        op7.f(this.currentAccount).b(this, op7.h2);
        op7.f(this.currentAccount).b(this, op7.g2);
        op7.f(this.currentAccount).b(this, op7.f2);
        op7.f(this.currentAccount).b(this, op7.e2);
        op7.e().b(this, op7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ye7.j1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = op7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new ag1(this, b)), this.classGuid);
        setBulletinDelegate(new oz(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.l4);
        op7.f(this.currentAccount).n(this, op7.h2);
        op7.f(this.currentAccount).n(this, op7.g2);
        op7.f(this.currentAccount).n(this, op7.f2);
        op7.f(this.currentAccount).n(this, op7.e2);
        op7.e().n(this, op7.C4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ug1 ug1Var = this.Y;
        if (ug1Var != null) {
            uyc uycVar = ug1Var.w;
            if (uycVar != null) {
                uycVar.b(false);
            }
            ug1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        bj4 bj4Var = bj4.f;
        if (bj4Var == null || !bj4Var.a) {
            return;
        }
        bj4 t = bj4.t();
        if (t.a) {
            tc0 tc0Var = (tc0) t.d;
            int i = dd0.G;
            tc0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.z().s0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        ug1 ug1Var = this.Y;
        if (ug1Var != null) {
            uyc uycVar = ug1Var.w;
            if (uycVar != null) {
                uycVar.b(true);
            }
            ug1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            tg1 tg1Var = this.F;
            if (tg1Var != null) {
                tg1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(brb.w0(null, brb.Zc, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.z0.e();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.z0.d();
        }
    }
}
