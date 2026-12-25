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
import org.telegram.tlgen.TLMethod_channels_getAdminLog;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_channels_reportAntiSpamFalsePositive;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yi1 extends e implements r28 {
    public static int U0 = 10;
    public static final int[] V0 = {v28.V, v28.r, v28.s, v28.C, v28.I0};
    public String A0;
    public jv6 B0;
    public final rp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final ni1 G0;
    public c97 H;
    public qi1 H0;
    public vi1 I;
    public final ArrayList I0;
    public TextView J;
    public final jv6 J0;
    public dy1 K;
    public li1 K0;
    public FrameLayout L;
    public int L0;
    public cc2 M;
    public hi1 M0;
    public LinearLayout N;
    public dg2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final xi1 P0;
    public do1 Q;
    public long Q0;
    public t7 R;
    public int R0;
    public long S;
    public int S0;
    public boolean T;
    public final RectF T0;
    public boolean U;
    public AnimatorSet V;
    public boolean W;
    public final int[] X;
    public boolean Y;
    public boolean Z;
    public final kb5 a;
    public n22 a0;
    public final jo0 b;
    public wi1 b0;
    public final jo0 c;
    public qh7 c0;
    public final ox3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public q4b g0;
    public final ArrayList h;
    public me h0;
    public iz i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final jv6 p0;
    public final jv6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ew w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public au y;
    public ArrayList y0;
    public TLRPC.TL_channelAdminLogEventsFilter z0;

    public yi1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new jv6();
        this.q0 = new jv6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new rp(V0);
        this.D0 = new HashMap();
        this.G0 = new ni1(this);
        this.I0 = new ArrayList();
        this.J0 = new jv6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new xi1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        ia5 ia5Var = this.glassEngine;
        ia5Var.a = new ei1(this);
        kb5 kb5Var = new kb5();
        this.a = kb5Var;
        jo0 jo0Var = new jo0(kb5Var, kb5Var, kb5Var);
        this.b = jo0Var;
        jo0Var.j = ia5Var;
        if (Build.VERSION.SDK_INT < 31 || !xwa.f()) {
            this.d = null;
            this.e = 0;
            jo0 jo0Var2 = new jo0(kb5Var, kb5Var, kb5Var);
            this.c = jo0Var2;
            jo0Var2.j = this.glassEngine;
        } else {
            ox3 ox3Var = new ox3(false);
            this.d = ox3Var;
            this.glassEngine.a(ox3Var);
            jb5 jb5Var = new jb5(kb5Var);
            jb5Var.d = ox3Var;
            jb5Var.e = -3;
            jb5Var.f = kb5Var;
            if (ml6.e(262144)) {
                jb5 jb5Var2 = new jb5(kb5Var);
                jb5Var2.d = ox3Var;
                jb5Var2.e = -2;
                jb5Var2.f = kb5Var;
                jo0 jo0Var3 = new jo0(jb5Var2, jb5Var2, jb5Var2);
                this.c = jo0Var3;
                jo0Var3.j = this.glassEngine;
                int M = ml6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
                jo0Var3.d = M;
                jo0Var3.e = M;
                jo0Var3.k = true;
                this.e = 0;
            } else {
                jo0 jo0Var4 = new jo0(jb5Var, jb5Var, jb5Var);
                this.c = jo0Var4;
                jo0Var4.j = this.glassEngine;
                int M2 = ml6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
                jo0Var4.d = M2;
                jo0Var4.e = M2;
                this.e = cn.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static s89 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (nr2 nr2Var : (nr2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nr2.class)) {
            if (nr2Var != null) {
                Drawable drawable = nr2Var.c;
                if (drawable instanceof s89) {
                    return (s89) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, qh7 qh7Var) {
        if (qh7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = qh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = qh7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            qh7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = uo6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        qh7Var.w5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = cn.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            yx1.p();
            spannableStringBuilder.setSpan(yx1.g(cn.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final qh7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        qh7 qh7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                qh7Var = null;
                break;
            }
            qh7Var = (qh7) arrayList2.get(i);
            if (qh7Var != null && qh7Var.U == ee2.b && qh7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (qh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((qh7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                rk4.g(e, true);
            }
            qh7Var = new qh7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        qh7Var.U = ee2.b;
        if (!z2 || arrayList.size() <= 1) {
            qh7Var.J0 = -1L;
        } else {
            qh7Var.J0 = j;
        }
        byte b3 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qh7.R5(uo6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new m20(b3)).distinct().map(new fi1(this, b)).filter(new zi(b3)).limit(4L).toArray())), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            s89 X0 = X0(qh7Var.v);
            if (X0 == null) {
                X0 = new s89(uo6.M0(z ? 2131750959 : 2131750958, null));
                Typeface o = cn.o();
                jp jpVar = X0.a;
                jpVar.x(o);
                jpVar.w(cn.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                X0.a.t(uo6.M0(z ? 2131750959 : 2131750958, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), cn.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new nr2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        qh7Var.v = spannableStringBuilder;
        qh7 qh7Var2 = arrayList.size() > 0 ? (qh7) y50.g(1, arrayList) : null;
        if (qh7Var2 != null) {
            long j3 = qh7Var2.T;
            jv6 jv6Var = this.J0;
            if (!jv6Var.d(j3)) {
                long j4 = qh7Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                jv6Var.k(j4, Integer.valueOf(i2));
            }
            qh7Var.m1 = ((Integer) jv6Var.f(qh7Var2.T)).intValue();
        }
        return qh7Var;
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
    public final void R0(Bundle bundle, long j) {
        TLRPC.Chat chat = this.f;
        if (!chat.megagroup || this.y0 == null || !fh2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (qh7.F1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(qh7 qh7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        if (qh7Var.D == 3) {
            efVar.X = uo6.M0(2131747747, null);
        } else {
            efVar.X = uo6.a0(null, null, 2131747774, qh7Var.I0().mime_type);
        }
        showDialog(efVar);
    }

    public final void T0(boolean z) {
        au auVar = this.y;
        if (auVar == null || this.n0) {
            return;
        }
        int K0 = auVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.I.getClass();
            if (K0 > (z ? 4 : 1) || this.w0 || this.v0) {
                return;
            }
            f1(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (i57.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (i57.e0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U0(View view, float f, float f2) {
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
        TLRPC.User b2;
        yi1 yi1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        qh7 messageObject = view instanceof dg2 ? ((dg2) view).getMessageObject() : view instanceof do1 ? ((do1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.i1() != 0) {
                    c = 1;
                }
            } else {
                if (qh7.d5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.E4() || messageObject.T2()) {
                    num = 5;
                    TLRPC.InputStickerSet n1 = qh7.n1(messageObject.k);
                    if (n1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (n1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.s4()) {
                        if (messageObject.s4()) {
                            boolean z2 = e41.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.R3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.I0() != null || messageObject.U3() || qh7.X4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            mk4 fileLoader = yi1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (mk4.P(message2, false, true).exists()) {
                                z = true;
                            }
                        }
                        if (z) {
                            if (messageObject.I0() != null && (str = messageObject.I0().mime_type) != null) {
                                if (messageObject.M0().toLowerCase().endsWith("attheme")) {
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
            yi1Var.c0 = messageObject;
            if (yi1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            qh7 qh7Var = messageObject;
            TLRPC.Chat chat = yi1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        x56 x56Var = new x56(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().P0(chat.id), null, this, chat.id, false, fh2.V(chat));
                        x56Var.d2 = false;
                        x56Var.show();
                        return true;
                    }
                }
                yi1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != yi1Var.getMessagesController().R3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof do1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = yi1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(yi1Var.getThemedColor(d7c.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, cn.M(10.0f), cn.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) uo6.M0(2131750918, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) uo6.M0(2131752454, null));
                        spannableStringBuilder.setSpan(new y51(yi1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        u51 I = b61.b0(yi1Var).I(R.raw.msg_antispam, uo6.M0(2131752397, null), cn.K2(uo6.M0(2131752398, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    y50.t(null, 2131745781, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            qh7 qh7Var2 = yi1Var.c0;
            if (qh7Var2.D == 0 || qh7Var2.z != null) {
                y50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = yi1Var.c0.L1;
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
                            showDialog(new jnb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        up5 up5Var = new up5(chat.id, 0);
                        TLRPC.ChatFull P0 = yi1Var.getMessagesController().P0(chat.id);
                        if (P0 != null) {
                            up5Var.q0(P0);
                            yi1Var.presentFragment(up5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && fh2.y(13, chat)) {
                        nn2 nn2Var = new nn2(yi1Var.getParentActivity(), chat);
                        nn2Var.u1 = new ji1(yi1Var);
                        yi1Var.showDialog(nn2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = yi1Var.c0.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && qh7.Y3(messageMedia.webpage.document)) {
                    y50.u(null, 2131745492, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    y50.t(null, 2131754170, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(uo6.M0(2131745493, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(uo6.M0(2131745015, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        y50.t(null, 2131754168, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(uo6.M0(2131745493, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(uo6.M0(2131745015, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        y50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(uo6.M0(2131745493, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(uo6.M0(2131745015, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = yi1Var.c0.k;
                        if (qh7.r1(message3) == null || !qh7.Q3(qh7.r1(message3).document)) {
                            arrayList.add(uo6.M0(2131754362, null));
                        } else {
                            arrayList.add(uo6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = yi1Var.c0.k.media.user_id;
                        TLRPC.User b22 = j != 0 ? cq7.w1(yi1Var.currentAccount).b2(Long.valueOf(j)) : null;
                        if (b22 != null && b22.id != yuc.h(yi1Var.currentAccount).e() && h03.r(yi1Var.currentAccount).j0.get(Long.valueOf(b22.id)) == null) {
                            y50.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(yi1Var.c0.k.media.phone_number)) {
                            y50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(uo6.M0(2131752577, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (qh7.X4(yi1Var.c0.k)) {
                y50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(uo6.M0(2131745015, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (yi1Var.c0.U3()) {
                    y50.u(null, 2131745473, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(uo6.M0(2131745015, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (yi1Var.c0.I0() != null) {
                        if (qh7.Y3(yi1Var.c0.I0())) {
                            str2 = null;
                            y50.u(null, 2131745492, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        y50.u(str2, 2131745493, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(uo6.M0(2131745015, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        y50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            gi1 gi1Var = new gi1(yi1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (fh2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = qh7Var.k) != null && message.from_id != null && (b2 = yi1Var.getMessagesController().b2(Long.valueOf(yi1Var.c0.k.from_id.user_id))) != null && !lvc.D(b2)) {
                    yi1Var.getMessagesController().M0(chat, b2, new cx0(yi1Var, arrayList, arrayList3, arrayList2, gi1Var, (byte) 2));
                    return true;
                }
            }
            gi1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        yi1Var.c0 = messageObject;
        if (yi1Var.getParentActivity() != null) {
        }
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            me meVar = new me((byte) 7, (Context) getParentActivity(), (Object) this);
            this.h0 = meVar;
            meVar.setOutlineProvider(new tk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            iz izVar = new iz(getParentActivity());
            this.i0 = izVar;
            izVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, eff.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, eff.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            wi1 wi1Var = this.b0;
            me meVar2 = this.h0;
            int i = cn.u;
            wi1Var.addView(meVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        ArrayList arrayList;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.I0.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i >= arrayList4.size()) {
                ArrayList arrayList5 = this.t0;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                return;
            }
            qh7 qh7Var = (qh7) arrayList4.get(i);
            long j = (qh7Var == null || (tL_channelAdminLogEvent2 = qh7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (qh7Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                qh7Var.m1 = i2;
            }
            int i3 = i + 1;
            qh7 qh7Var2 = i3 < arrayList4.size() ? (qh7) arrayList4.get(i3) : null;
            long j2 = (qh7Var2 == null || (tL_channelAdminLogEvent = qh7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(qh7Var);
            } else {
                arrayList2.add(qh7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = qh7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((qh7) arrayList3.get(size2)).U == ee2.b; size2--) {
                    arrayList6.add((qh7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    qh7 qh7Var3 = (qh7) y50.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(qh7Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (qh7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, qh7Var3);
                        arrayList2.add(qh7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = qh7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        qh7Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = qh7Var.T;
                    qh7 Q0 = Q0(j3, qh7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    qh7 qh7Var4 = (qh7) y50.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(qh7Var4.T, qh7Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void Y0(boolean z) {
        if (this.Q.getTag() == null || this.T) {
            return;
        }
        if (!this.W || this.U) {
            this.Q.setTag(null);
            if (!z) {
                AnimatorSet animatorSet = this.V;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.V = null;
                }
                this.Q.setAlpha(0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.V = animatorSet2;
            animatorSet2.setDuration(150L);
            this.V.playTogether(ObjectAnimator.ofFloat(this.Q, "alpha", 0.0f));
            this.V.addListener(new p01(this, (byte) 6));
            this.V.setStartDelay(500L);
            this.V.start();
        }
    }

    public final void Z0(int i) {
        ox3 ox3Var;
        if (Build.VERSION.SDK_INT < 31 || (ox3Var = this.d) == null) {
            return;
        }
        if (pge.a(i, 4)) {
            sa5 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            ox3Var.h(e);
        }
        wi1 wi1Var = this.b0;
        Objects.requireNonNull(wi1Var);
        ox3Var.e(new ud0(wi1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, qh7] */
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
    public final void a1(int i, ArrayList arrayList, Integer num) {
        TLRPC.Chat O0;
        File file;
        TLRPC.User b2;
        if (this.c0 == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        li1 li1Var = this.K0;
        if (li1Var != null) {
            li1Var.dismiss();
        }
        qh7 qh7Var = this.c0;
        if (qh7Var != null) {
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
                    String str = qh7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !bs1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        mk4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.c0.k;
                        fileLoader.getClass();
                        str = mk4.P(message, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || e41.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = qh7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        mk4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.c0.k;
                        fileLoader2.getClass();
                        File P = mk4.P(message2, false, true);
                        if (P.exists()) {
                            file = P;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            au auVar = this.y;
                            if (auVar != null) {
                                if (auVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.l0 = K0;
                                    en9 en9Var = (en9) this.w.N(K0);
                                    if (en9Var != null) {
                                        this.m0 = en9Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            c7c r = d7c.r(file, this.c0.M0(), null, true);
                            if (r != null) {
                                presentFragment(new y9c(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = uo6.M0(R.string.AppName, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = uo6.M0(2131748842, null);
                                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                showDialog(efVar);
                            }
                        } else if (uo6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = uo6.M0(R.string.AppName, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = uo6.M0(2131748843, null);
                            alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                            showDialog(efVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = qh7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !bs1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        mk4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = mk4.P(message3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.c0.I0().mime_type);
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131745015, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new jnb(getParentActivity(), this, qh7.n1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !e41.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = mk4.D(this.c0.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.c0.W0();
                                }
                                String str4 = D;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !bs1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    mk4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = mk4.P(message4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.c0.U3() ? 3 : 2, str4, this.c0.I0() != null ? this.c0.I0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            break;
                        case 11:
                            cq7.w1(this.currentAccount).K4(this.c0, qh7Var.I0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new zy2(bundle));
                                    break;
                                case 16:
                                    cn.g(qh7Var.k.media.phone_number);
                                    b61.b0(this).i(uo6.M0(2131746860, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(im3.n(this.d0.peer)));
                                                TLRPC.ChannelParticipant channelParticipant = this.d0;
                                                if (channelParticipant.banned_rights == null) {
                                                    channelParticipant.banned_rights = new TLRPC.TL_chatBannedRights();
                                                }
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.d0.banned_rights;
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
                                                getMessagesController().g5(chat.id, b22, null, this.d0.banned_rights, true, getFragmentForAlert(1), new f31(this, b22, (byte) 21));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLMethod_channels_reportAntiSpamFalsePositive tLMethod_channels_reportAntiSpamFalsePositive = new TLMethod_channels_reportAntiSpamFalsePositive();
                                            tLMethod_channels_reportAntiSpamFalsePositive.channel = getMessagesController().j1(chat.id);
                                            tLMethod_channels_reportAntiSpamFalsePositive.msg_id = this.c0.P1();
                                            getConnectionsManager().sendRequest(tLMethod_channels_reportAntiSpamFalsePositive, new di1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().d0(chat.id, getMessagesController().q1(this.c0.k.from_id), false, new hi1(this, b));
                                            if ((this.c0.k.from_id instanceof TLRPC.TL_peerUser) && b61.a(this) && (b2 = getMessagesController().b2(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                b61.D(this, b2, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = qh7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !bs1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        mk4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = mk4.P(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || e41.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = qh7Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        TLRPC.User b23 = cq7.w1(this.currentAccount).b2(Long.valueOf(d1));
                        if (b23 != null) {
                            spannableStringBuilder.append((CharSequence) h03.m(0, b23.first_name, b23.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (O0 = cq7.w1(this.currentAccount).O0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(qh7Var.v)) {
                    spannableStringBuilder.append((CharSequence) qh7Var.k.message);
                } else {
                    spannableStringBuilder.append(qh7Var.v);
                }
                cn.g(spannableStringBuilder);
                b61.b0(this).i(uo6.M0(2131748228, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.qf));
        hashSet.add(Integer.valueOf(d7c.pf));
        hashSet.add(Integer.valueOf(d7c.Ac));
        hashSet.add(Integer.valueOf(d7c.bf));
        hashSet.add(Integer.valueOf(d7c.Cc));
        hashSet.add(Integer.valueOf(d7c.Bc));
        hashSet.add(Integer.valueOf(d7c.df));
        hashSet.add(Integer.valueOf(d7c.cf));
        hashSet.add(Integer.valueOf(d7c.gd));
        hashSet.add(Integer.valueOf(d7c.Ue));
        hashSet.add(Integer.valueOf(d7c.fd));
        hashSet.add(Integer.valueOf(d7c.Te));
        hashSet.add(Integer.valueOf(d7c.Bb));
        hashSet.add(Integer.valueOf(d7c.zc));
        hashSet.add(Integer.valueOf(d7c.Ab));
        hashSet.add(Integer.valueOf(d7c.yc));
        hashSet.add(Integer.valueOf(d7c.Lb));
        hashSet.add(Integer.valueOf(d7c.Fd));
        hashSet.add(Integer.valueOf(d7c.ve));
        hashSet.add(Integer.valueOf(d7c.wc));
        hashSet.add(Integer.valueOf(d7c.ue));
        hashSet.add(Integer.valueOf(d7c.vc));
        hashSet.add(Integer.valueOf(d7c.te));
        hashSet.add(Integer.valueOf(d7c.uc));
        hashSet.add(Integer.valueOf(d7c.se));
        hashSet.add(Integer.valueOf(d7c.tc));
        hashSet.add(Integer.valueOf(d7c.re));
        hashSet.add(Integer.valueOf(d7c.sc));
        hashSet.add(Integer.valueOf(d7c.qe));
        hashSet.add(Integer.valueOf(d7c.rc));
        hashSet.add(Integer.valueOf(d7c.pe));
        hashSet.add(Integer.valueOf(d7c.qc));
        hashSet.add(Integer.valueOf(d7c.oe));
        hashSet.add(Integer.valueOf(d7c.pc));
        hashSet.add(Integer.valueOf(d7c.ne));
        hashSet.add(Integer.valueOf(d7c.oc));
        hashSet.add(Integer.valueOf(d7c.me));
        hashSet.add(Integer.valueOf(d7c.nc));
        hashSet.add(Integer.valueOf(d7c.le));
        hashSet.add(Integer.valueOf(d7c.mc));
        hashSet.add(Integer.valueOf(d7c.ke));
        hashSet.add(Integer.valueOf(d7c.lc));
        hashSet.add(Integer.valueOf(d7c.je));
        hashSet.add(Integer.valueOf(d7c.kc));
        hashSet.add(Integer.valueOf(d7c.ge));
        hashSet.add(Integer.valueOf(d7c.ie));
        hashSet.add(Integer.valueOf(d7c.he));
        hashSet.add(Integer.valueOf(d7c.fe));
        hashSet.add(Integer.valueOf(d7c.gc));
        hashSet.add(Integer.valueOf(d7c.ee));
        hashSet.add(Integer.valueOf(d7c.fc));
        hashSet.add(Integer.valueOf(d7c.de));
        hashSet.add(Integer.valueOf(d7c.ec));
        hashSet.add(Integer.valueOf(d7c.ce));
        hashSet.add(Integer.valueOf(d7c.Wb));
        hashSet.add(Integer.valueOf(d7c.ae));
        hashSet.add(Integer.valueOf(d7c.Yb));
        hashSet.add(Integer.valueOf(d7c.Zd));
        hashSet.add(Integer.valueOf(d7c.dc));
        hashSet.add(Integer.valueOf(d7c.Yd));
        hashSet.add(Integer.valueOf(d7c.Vd));
        hashSet.add(Integer.valueOf(d7c.cc));
        hashSet.add(Integer.valueOf(d7c.Ud));
        hashSet.add(Integer.valueOf(d7c.bc));
        hashSet.add(Integer.valueOf(d7c.Td));
        hashSet.add(Integer.valueOf(d7c.Sd));
        hashSet.add(Integer.valueOf(d7c.Sb));
        hashSet.add(Integer.valueOf(d7c.Od));
        hashSet.add(Integer.valueOf(d7c.Rb));
        hashSet.add(Integer.valueOf(d7c.Nd));
        hashSet.add(Integer.valueOf(d7c.Md));
        hashSet.add(Integer.valueOf(d7c.Qb));
        hashSet.add(Integer.valueOf(d7c.Ld));
        hashSet.add(Integer.valueOf(d7c.Pb));
        hashSet.add(Integer.valueOf(d7c.Kd));
        hashSet.add(Integer.valueOf(d7c.Ob));
        hashSet.add(Integer.valueOf(d7c.Jd));
        hashSet.add(Integer.valueOf(d7c.Id));
        hashSet.add(Integer.valueOf(d7c.Gd));
        hashSet.add(Integer.valueOf(d7c.Cd));
        hashSet.add(Integer.valueOf(d7c.Kb));
        hashSet.add(Integer.valueOf(d7c.Bd));
        hashSet.add(Integer.valueOf(d7c.Jb));
        hashSet.add(Integer.valueOf(d7c.zd));
        hashSet.add(Integer.valueOf(d7c.yd));
        hashSet.add(Integer.valueOf(d7c.xd));
        hashSet.add(Integer.valueOf(d7c.wd));
        hashSet.add(Integer.valueOf(d7c.Ib));
        hashSet.add(Integer.valueOf(d7c.vd));
        hashSet.add(Integer.valueOf(d7c.ud));
        hashSet.add(Integer.valueOf(d7c.td));
        hashSet.add(Integer.valueOf(d7c.rd));
        hashSet.add(Integer.valueOf(d7c.qd));
        hashSet.add(Integer.valueOf(d7c.ka));
        hashSet.add(Integer.valueOf(d7c.l7));
        hashSet.add(Integer.valueOf(d7c.tb));
        hashSet.add(Integer.valueOf(d7c.pd));
        hashSet.add(Integer.valueOf(d7c.od));
        hashSet.add(Integer.valueOf(d7c.Hb));
        hashSet.add(Integer.valueOf(d7c.Gb));
        hashSet.add(Integer.valueOf(d7c.nd));
        hashSet.add(Integer.valueOf(d7c.md));
        hashSet.add(Integer.valueOf(d7c.ld));
        hashSet.add(Integer.valueOf(d7c.Fb));
        hashSet.add(Integer.valueOf(d7c.Eb));
        hashSet.add(Integer.valueOf(d7c.kd));
        hashSet.add(Integer.valueOf(d7c.jd));
        hashSet.add(Integer.valueOf(d7c.id));
        hashSet.add(Integer.valueOf(d7c.Db));
        hashSet.add(Integer.valueOf(d7c.Cb));
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.Sc));
        hashSet.add(Integer.valueOf(d7c.Rc));
        hashSet.add(Integer.valueOf(d7c.Qc));
        hashSet.add(Integer.valueOf(d7c.Pc));
        hashSet.add(Integer.valueOf(d7c.Xc));
        hashSet.add(Integer.valueOf(d7c.Wc));
        hashSet.add(Integer.valueOf(d7c.Vc));
        hashSet.add(Integer.valueOf(d7c.Uc));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.qb));
        hashSet.add(Integer.valueOf(d7c.pb));
        hashSet.add(Integer.valueOf(d7c.ob));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.i8));
        hashSet.add(Integer.valueOf(d7c.h8));
        hashSet.add(Integer.valueOf(d7c.g8));
        hashSet.add(Integer.valueOf(d7c.f8));
        hashSet.add(Integer.valueOf(d7c.e8));
        hashSet.add(Integer.valueOf(d7c.d8));
        hashSet.add(Integer.valueOf(d7c.c8));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.v8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cn.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        f8c.h(d7c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), eff.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(cn.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(d7c.k7), getThemedColor(d7c.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new eh((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        ki1 ki1Var = new ki1(this, this.b0.getContext(), (byte) 0);
        ki1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        ki1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        li1 li1Var = new li1(this, ki1Var);
        this.K0 = li1Var;
        li1Var.e = true;
        li1Var.c = (short) 220;
        li1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        ki1Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - ki1Var.getMeasuredWidth()) + rect.left) - cn.M(28.0f);
        if (left < cn.M(6.0f)) {
            left = cn.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - cn.M(6.0f)) - ki1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - cn.M(6.0f)) - ki1Var.getMeasuredWidth();
        }
        if (cn.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = cn.M(48.0f) + ki1Var.getMeasuredHeight();
        int J = this.b0.J();
        if (J > cn.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > cn.M(240.0f)) {
                i += cn.M(240.0f) - M;
            }
            if (i < this.w.getY() + cn.M(24.0f)) {
                i = (int) (this.w.getY() + cn.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - cn.M(8.0f)) {
                    i = i3 - cn.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : cn.m;
        }
        ki1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull P0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().p4(tL_channels_channelParticipants.users, false);
            getMessagesController().i4(tL_channels_channelParticipants.chats, false);
            this.y0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (P0 = getMessagesController().P0(chat.id)) != null && P0.antispam) {
                mi1 mi1Var = new mi1();
                mi1Var.user_id = getMessagesController().R3;
                mi1Var.peer = getMessagesController().C1(mi1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tLMethod_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_getUsers, new di1(this, (byte) 1));
                }
                this.y0.add(0, mi1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.y0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new dg2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        d7c.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!cn.S1());
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        cc2 cc2Var = new cc2(context, null, false, null);
        this.M = cc2Var;
        iv1 iv1Var = cc2Var.h;
        if (iv1Var != null) {
            iv1Var.setTextSizePx(cn.M(17.5f));
        }
        iv1 iv1Var2 = cc2Var.r;
        if (iv1Var2 != null) {
            iv1Var2.setTextSizePx(cn.M(13.5f));
        }
        cc2Var.p0 = true;
        this.M.setOccupyStatusBar(!cn.S1());
        this.actionBar.addView(this.M, 0, eff.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.z().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new j40(this, b2);
        this.R = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        cc2 cc2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        cc2Var2.setTitle(chat.title);
        this.M.setSubtitle(uo6.M0(2131750997, null));
        this.M.setChatAvatar(chat);
        pi1 pi1Var = new pi1(this, context);
        this.fragmentView = pi1Var;
        this.b0 = pi1Var;
        pi1Var.setOccupyStatusBar(!cn.S1());
        this.b0.O(d7c.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        po0 p = che.p(this.resourceProvider);
        jo0 jo0Var = this.c;
        aVar.U(jo0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, eff.e(-1, -2, 17));
        this.L.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.O.setImageResource(R.drawable.large_log_actions);
        this.O.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.O.setVisibility(8);
        this.N.addView(this.O, eff.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(d7c.f0(cn.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = d7c.Tc;
        f8c.X(acVar, i2, null);
        this.P.setPadding(cn.M(8.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        this.N.addView(this.P, eff.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, eff.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ew ewVar = new ew((byte) 5, context, (Object) this);
        this.w = ewVar;
        ewVar.setOnItemClickListener(new bw6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ew ewVar2 = this.w;
        vi1 vi1Var = new vi1(this, context);
        this.I = vi1Var;
        ewVar2.setAdapter(vi1Var);
        this.w.setClipToPadding(false);
        ew ewVar3 = this.w;
        int i3 = cn.m;
        int i4 = this.e;
        ewVar3.setPadding(0, cn.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, cn.M(60.0f) + i4 + cn.n);
        ew ewVar4 = this.w;
        qi1 qi1Var = new qi1(this, this.w, this.resourceProvider);
        this.H0 = qi1Var;
        ewVar4.setItemAnimator(qi1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        au auVar = new au(this);
        this.y = auVar;
        auVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        c97 c97Var = new c97(this.w, this.y);
        this.H = c97Var;
        c97Var.h = new ei1(this);
        c97Var.i = this.P0;
        this.b0.addView(this.w, eff.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        n22 n22Var = new n22(context);
        this.a0 = n22Var;
        n22Var.setup(this.b);
        this.a0.setFadeZoneTop(cn.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m);
        this.a0.setFadeHeightTop(cn.M(60.0f));
        this.a0.setFadeZoneBottom(cn.M(7.0f) + cn.M(44.0f) + cn.M(9.0f) + cn.n);
        this.a0.setFadeHeightBottom(cn.M(60.0f));
        this.b0.addView(this.a0, eff.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, eff.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(d7c.f0(cn.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, eff.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        this.s.setProgressColor(d7c.v0(null, i2, false));
        this.n.addView(this.s, eff.e(32, 32, 17));
        do1 do1Var = new do1(context);
        this.Q = do1Var;
        do1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, eff.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        z6c z6cVar = this.resourceProvider;
        dy1 dy1Var = new dy1(context, z6cVar, che.b(z6cVar), jo0Var);
        this.K = dy1Var;
        dy1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-cn.n);
        this.K.c(4, true, false);
        dy1 dy1Var2 = this.K;
        ho0 c = dy1Var2.n.c(dy1Var2, null, false);
        c.q(dy1Var2.r);
        k09.s(c, cn.M(22.0f), 6.0f);
        dy1Var2.w = c;
        this.b0.addView(this.K, eff.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ii1
            public final /* synthetic */ yi1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                yi1 yi1Var = this.b;
                switch (b4) {
                    case 0:
                        if (yi1Var.getParentActivity() != null) {
                            mb mbVar = new mb(yi1Var, yi1Var.z0, yi1Var.B0, yi1Var.f.megagroup);
                            mbVar.V0(yi1Var.y0);
                            mbVar.a2 = new ei1(yi1Var);
                            yi1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        boolean z = yi1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(uo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(uo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.V = uo6.M0(2131750898, null);
                        yi1Var.showDialog(efVar);
                        break;
                    default:
                        if (yi1Var.getParentActivity() != null) {
                            cn.x1(yi1Var.R.getSearchField());
                            yi1Var.showDialog((h01) el.o(yi1Var.getParentActivity(), new ci1(yi1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(cn.o());
        f8c.X(this.J, d7c.mf, null);
        this.J.setText(uo6.M0(2131745545, null));
        this.J.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        this.K.getContainer().addView(this.J, eff.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: ii1
            public final /* synthetic */ yi1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                yi1 yi1Var = this.b;
                switch (b4) {
                    case 0:
                        if (yi1Var.getParentActivity() != null) {
                            mb mbVar = new mb(yi1Var, yi1Var.z0, yi1Var.B0, yi1Var.f.megagroup);
                            mbVar.V0(yi1Var.y0);
                            mbVar.a2 = new ei1(yi1Var);
                            yi1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        boolean z = yi1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(uo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(uo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.V = uo6.M0(2131750898, null);
                        yi1Var.showDialog(efVar);
                        break;
                    default:
                        if (yi1Var.getParentActivity() != null) {
                            cn.x1(yi1Var.R.getSearchField());
                            yi1Var.showDialog((h01) el.o(yi1Var.getParentActivity(), new ci1(yi1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.e0.setVisibility(4);
        this.e0.setFocusable(true);
        this.e0.setFocusableInTouchMode(true);
        this.e0.setClickable(true);
        this.e0.setPadding(0, cn.M(3.0f), 0, 0);
        this.b0.addView(this.e0, eff.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        f8c.s(this.f0, d7c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, eff.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: ii1
            public final /* synthetic */ yi1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                yi1 yi1Var = this.b;
                switch (b4) {
                    case 0:
                        if (yi1Var.getParentActivity() != null) {
                            mb mbVar = new mb(yi1Var, yi1Var.z0, yi1Var.B0, yi1Var.f.megagroup);
                            mbVar.V0(yi1Var.y0);
                            mbVar.a2 = new ei1(yi1Var);
                            yi1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        boolean z = yi1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(uo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(uo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.V = uo6.M0(2131750898, null);
                        yi1Var.showDialog(efVar);
                        break;
                    default:
                        if (yi1Var.getParentActivity() != null) {
                            cn.x1(yi1Var.R.getSearchField());
                            yi1Var.showDialog((h01) el.o(yi1Var.getParentActivity(), new ci1(yi1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        q4b q4bVar = new q4b(context);
        this.g0 = q4bVar;
        f8c.W(q4bVar, d7c.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(cn.o());
        this.e0.addView(this.g0, eff.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            cn.X3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            cn.X3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ew ewVar5 = this.w;
        ewVar5.a2 = true;
        ewVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(cn.M(51.0f));
        this.b0.addView(this.x, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        qh7 qh7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        cq7.w1(this.currentAccount).p4(tL_channels_adminLogResults.users, false);
        cq7.w1(this.currentAccount).i4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.s0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            b = 1;
            if (i2 >= tL_channels_adminLogResults.events.size()) {
                break;
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            jv6 jv6Var = this.p0;
            if (jv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                qh7 qh7Var2 = new qh7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (qh7Var2.U != ee2.y) {
                    jv6Var.k(tL_channelAdminLogEvent.id, qh7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            qh7 qh7Var3 = (qh7) arrayList.get(size);
            if (qh7Var3 != null && qh7Var3.U != ee2.a && qh7Var3.P1() >= 0) {
                this.q0.k(qh7Var3.P1(), qh7Var3);
            }
            if (qh7Var3 != null && (message = qh7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            qh7Var = null;
                            break;
                        }
                        if (size != i3) {
                            qh7Var = (qh7) arrayList.get(i3);
                            if (qh7Var.U != ee2.b && qh7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (qh7Var != null) {
                        qh7Var3.C = qh7Var;
                    }
                }
                arrayList2.add(qh7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            i57.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new hi1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        cn.X3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        vi1 vi1Var = this.I;
        if (vi1Var != null) {
            vi1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dg2 dg2Var;
        qh7 messageObject;
        dg2 dg2Var2;
        qh7 messageObject2;
        dg2 dg2Var3;
        qh7 messageObject3;
        boolean z;
        if (i == v28.r4) {
            ew ewVar = this.w;
            if (ewVar != null) {
                ewVar.n1();
                return;
            }
            return;
        }
        if (i != v28.j2) {
            if (i == v28.h2 || i == v28.i2) {
                ew ewVar2 = this.w;
                if (ewVar2 != null) {
                    int childCount = ewVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null) {
                            if (qh7.d5(messageObject.k) || messageObject.U3()) {
                                dg2Var.h4(false, true, false);
                            } else if (messageObject.s4() && !MediaController.x().H(messageObject)) {
                                dg2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != v28.g2) {
                if (i != v28.I4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(d7c.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
                return;
            }
            Integer num = (Integer) objArr[0];
            ew ewVar3 = this.w;
            if (ewVar3 != null) {
                int childCount2 = ewVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof dg2) && (messageObject2 = (dg2Var2 = (dg2) childAt2).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                        qh7 qh7Var = MediaController.x().y0;
                        if (qh7Var != null) {
                            messageObject2.b0 = qh7Var.b0;
                            messageObject2.i0 = qh7Var.i0;
                            messageObject2.j0 = qh7Var.j0;
                            dg2Var2.n4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((qh7) objArr[0]).s4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof dg2) {
                    dg2 dg2Var4 = (dg2) childAt3;
                    qh7 messageObject4 = dg2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.s4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = dg2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(dg2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                qh7 qh7Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-cn.u) - 100);
                    this.fragmentView.invalidate();
                    if (qh7Var2 != null && qh7Var2.s4() && (this.Z || MediaController.x().L0 != null)) {
                        MediaController.x().i0(false);
                    }
                }
            }
        }
        ew ewVar4 = this.w;
        if (ewVar4 != null) {
            int childCount4 = ewVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof dg2) && (messageObject3 = (dg2Var3 = (dg2) childAt4).getMessageObject()) != null) {
                    if (qh7.d5(messageObject3.k) || messageObject3.U3()) {
                        dg2Var3.h4(false, true, false);
                    } else if (messageObject3.s4()) {
                        dg2Var3.o0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.T5();
                            dg2Var3.invalidate();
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

    public final void e1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        cq7.w1(this.currentAccount).p4(tL_channels_adminLogResults.users, false);
        cq7.w1(this.currentAccount).i4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            jv6 jv6Var = this.p0;
            if (jv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                qh7 qh7Var = new qh7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (qh7Var.U != ee2.y && (((tL_channelAdminLogEvent = qh7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !jv6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, qh7Var);
                    jv6Var.k(tL_channelAdminLogEvent2.id, qh7Var);
                    z = true;
                }
            }
        }
        if (this.I == null || !z) {
            return;
        }
        W0();
        this.I.f();
    }

    public final void f1(boolean z) {
        vi1 vi1Var;
        if (this.w0) {
            return;
        }
        ArrayList arrayList = this.s0;
        if (z) {
            this.S = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                cn.X3(frameLayout, true, 0.3f, true, true);
                this.L.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.p0.b();
            arrayList.clear();
            this.r0.clear();
            W0();
        }
        this.w0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = cq7.k1(this.f);
        tLMethod_channels_getAdminLog.q = this.A0;
        tLMethod_channels_getAdminLog.limit = 50;
        if (z || arrayList.isEmpty()) {
            tLMethod_channels_getAdminLog.max_id = 0L;
        } else {
            tLMethod_channels_getAdminLog.max_id = this.S;
        }
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.B0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(cq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new di1(this, (byte) 3));
        if (!z || (vi1Var = this.I) == null) {
            return;
        }
        vi1Var.f();
    }

    public final void g1() {
        if (this.w == null || this.s0.isEmpty()) {
            return;
        }
        this.y.g1(this.t0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ye));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        arrayList.add(new h8c(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.u8));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mb));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Pd));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Tb));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qd));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ub));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.hc));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.jc));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ic));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.af));
        arrayList.add(new h8c(this.w, 131072, new Class[]{oj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (g8c) null, d7c.rf));
        View view = this.r;
        int i = d7c.Wc;
        arrayList.add(new h8c(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = cq7.k1(this.f);
        tLMethod_channels_getAdminLog.q = this.A0;
        tLMethod_channels_getAdminLog.limit = 10;
        tLMethod_channels_getAdminLog.max_id = 0L;
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        byte b = 0;
        if (this.B0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(cq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new di1(this, b));
    }

    public final void i1(boolean z) {
        ew ewVar = this.w;
        if (ewVar == null || this.y == null || ewVar.getChildCount() <= 0) {
            return;
        }
        int i = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : TLObject.FLAG_31;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
            View childAt = this.w.getChildAt(i3);
            this.w.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                int top = childAt.getTop();
                if (z) {
                    if (top >= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = U;
                } else {
                    if (top <= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = U;
                }
            }
        }
        if (view != null) {
            this.Q0 = view instanceof dg2 ? ((dg2) view).getMessageObject().T : view instanceof do1 ? ((do1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(qh7 qh7Var) {
        dg2 dg2Var = this.N0;
        if (dg2Var != null) {
            dg2Var.ie = 0;
            dg2Var.je = null;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121 A[LOOP:1: B:31:0x0098->B:42:0x0121, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1(qh7 qh7Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        qh7 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                vi1 vi1Var = this.I;
                int i3 = vi1Var.f;
                if (K0 >= i3 && K0 < vi1Var.h) {
                    qh7 qh7Var2 = (qh7) arrayList.get(K0 - i3);
                    if (qh7Var2.U != ee2.b && qh7Var2.P1() != 0 && !qh7Var2.C4()) {
                        i2 = K0 - this.I.f;
                        i = (qh7Var2.P1() < qh7Var.P1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(qh7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            hi1 hi1Var = this.M0;
                            if (hi1Var != null) {
                                cn.r(hi1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = qh7Var.P1();
                            int indexOf2 = arrayList.indexOf(qh7Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof dg2) {
                                    qh7 messageObject2 = ((dg2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.P1() == qh7Var.P1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        j1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-cn.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.C0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof do1) && (messageObject = ((do1) childAt).getMessageObject()) != null && messageObject.P1() == qh7Var.P1()) {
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
                                q0 = 0;
                            } else {
                                dg2 dg2Var = this.N0;
                                if (dg2Var == null) {
                                    dg2Var = new dg2(getParentActivity(), this.currentAccount);
                                    this.N0 = dg2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                dg2Var.l6 = chat != null;
                                dg2Var.q6 = fh2.T(chat) && chat.megagroup;
                                q0 = this.N0.q0(qh7Var, null, false);
                            }
                            int max = Math.max(-cn.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            j1(qh7Var);
                            xi1 xi1Var = this.P0;
                            xi1Var.a = qh7Var;
                            xi1Var.e = max;
                            c97 c97Var = this.H;
                            c97Var.b = i;
                            xi1Var.b = indexOf2;
                            xi1Var.d = max;
                            xi1Var.c = false;
                            c97Var.d(indexOf2, max, false, false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        this.H.b = i;
        indexOf = arrayList.indexOf(qh7Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        cq7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull P0 = messagesController.P0(chat.id);
        x56 x56Var = new x56(this.b0.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, P0, hashMap, this, P0.id, false, fh2.T(chat));
        x56Var.c2 = new oi1(this);
        x56Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(cn.M(8.0f), cn.M(3.0f), cn.M(8.0f), cn.M(3.0f));
            this.P.setText(cn.W2(uo6.M0(2131747770, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(cn.M(8.0f), cn.M(3.0f), cn.M(8.0f), cn.M(3.0f));
            this.P.setText(cn.W2(uo6.M0(2131747769, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.P;
        if (z) {
            SpannableStringBuilder W2 = cn.W2(uo6.M0(2131750935, null));
            n1(W2);
            acVar.setText(W2);
        } else {
            SpannableStringBuilder W22 = cn.W2(uo6.M0(2131750934, null));
            n1(W22);
            acVar.setText(W22);
        }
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
        v28.e().b(this, v28.r4);
        v28.f(this.currentAccount).b(this, v28.j2);
        v28.f(this.currentAccount).b(this, v28.i2);
        v28.f(this.currentAccount).b(this, v28.h2);
        v28.f(this.currentAccount).b(this, v28.g2);
        v28.e().b(this, v28.I4);
        f1(true);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = cq7.k1(this.f);
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = v28.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getParticipants, new di1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new f10((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.r4);
        v28.f(this.currentAccount).n(this, v28.j2);
        v28.f(this.currentAccount).n(this, v28.i2);
        v28.f(this.currentAccount).n(this, v28.h2);
        v28.f(this.currentAccount).n(this, v28.g2);
        v28.e().n(this, v28.I4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        wi1 wi1Var = this.b0;
        if (wi1Var != null) {
            hid hidVar = wi1Var.w;
            if (hidVar != null) {
                hidVar.b(false);
            }
            wi1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        tq4 tq4Var = tq4.f;
        if (tq4Var == null || !tq4Var.a) {
            return;
        }
        tq4 q = tq4.q();
        if (q.a) {
            ne0 ne0Var = (ne0) q.d;
            int i = xe0.J;
            ne0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.x().o0(this.j0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        wi1 wi1Var = this.b0;
        if (wi1Var != null) {
            hid hidVar = wi1Var.w;
            if (hidVar != null) {
                hidVar.b(true);
            }
            wi1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            vi1 vi1Var = this.I;
            if (vi1Var != null) {
                vi1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(d7c.v0(null, d7c.Tc, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.C0.e();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.C0.d();
        }
    }

    public final void p1() {
        ew ewVar = this.w;
        if (ewVar == null) {
            return;
        }
        int childCount = ewVar.getChildCount();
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
            if (childAt instanceof lg2) {
                lg2 lg2Var = (lg2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                lg2Var.f = y;
                lg2Var.h = backgroundSizeY;
            } else if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                int top = dg2Var.getTop();
                dg2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = dg2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                dg2Var.T3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - cn.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                qh7 messageObject = dg2Var.getMessageObject();
                if (this.h0 != null && messageObject.s4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = dg2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof do1) {
                do1 do1Var = (do1) childAt;
                do1Var.f0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (do1Var.T()) {
                    do1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof dg2) || (childAt instanceof do1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                qi1 qi1Var = this.H0;
                if ((qi1Var == null || (!qi1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof do1) && ((do1) childAt).getMessageObject().l0) {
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
        me meVar = this.h0;
        if (meVar != null) {
            if (z2) {
                MediaController.x().i0(true);
            } else {
                meVar.setTranslationY((-cn.u) - 100);
                this.fragmentView.invalidate();
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.s4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.b0((view instanceof dg2 ? ((dg2) view).getMessageObject() : ((do1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof dg2) && !(view3 instanceof do1)) {
            z = true;
        }
        this.U = z;
        if (view2 == null) {
            Y0(true);
            this.Q.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.U) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            Y0(!this.U);
        } else {
            if (view2.getAlpha() != 0.0f) {
                view2.setAlpha(0.0f);
            }
            AnimatorSet animatorSet = this.V;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.V = null;
            }
            if (this.Q.getTag() == null) {
                this.Q.setTag(1);
            }
            if (this.Q.getAlpha() != 1.0f) {
                this.Q.setAlpha(1.0f);
            }
            this.T = true;
        }
        int bottom2 = view2.getBottom() - this.w.getPaddingTop();
        if (bottom2 <= this.Q.getMeasuredHeight() || bottom2 >= (this.Q.getMeasuredHeight() << 1)) {
            this.Q.setTranslationY(0.0f);
        } else {
            this.Q.setTranslationY(((-r0.getMeasuredHeight()) << 1) + bottom2);
        }
    }

    public final void q1() {
        ew ewVar = this.w;
        if (ewVar != null) {
            int childCount = ewVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.E()) {
                            dg2Var.setDrawSelectionBackground(false);
                            dg2Var.y3(false, true);
                            dg2Var.A3(false, false, true);
                        }
                        dg2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.P1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            hi1 hi1Var = this.M0;
                            if (hi1Var != null) {
                                cn.r(hi1Var);
                            }
                            hi1 hi1Var2 = new hi1(this, b);
                            this.M0 = hi1Var2;
                            cn.h3(hi1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            dg2Var.H3(null);
                        } else {
                            dg2Var.H3(this.A0);
                        }
                        dg2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof do1) {
                    do1 do1Var = (do1) childAt;
                    do1Var.setMessageObject(do1Var.getMessageObject());
                    do1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
