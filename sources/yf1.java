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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yf1 extends e implements hq7 {
    public static int R0 = 10;
    public static final int[] S0 = {lq7.T, lq7.r, lq7.s, lq7.C, lq7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final mf1 D0;
    public my6 E;
    public pf1 E0;
    public vf1 F;
    public final ArrayList F0;
    public TextView G;
    public final ik6 G0;
    public iv1 H;
    public kf1 H0;
    public FrameLayout I;
    public int I0;
    public m82 J;
    public gf1 J0;
    public LinearLayout K;
    public fc2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final xf1 M0;
    public fl1 N;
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
    public mz1 X;
    public wf1 Y;
    public a77 Z;
    public final k15 a;
    public TLRPC.ChannelParticipant a0;
    public final ll0 b;
    public FrameLayout b0;
    public final ll0 c;
    public ImageView c0;
    public final gr3 d;
    public xpa d0;
    public final int e;
    public zc e0;
    public final TLRPC.Chat f;
    public ix f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final ik6 m0;
    public FrameLayout n;
    public final ik6 n0;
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
    public fu w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public zr y;
    public ik6 y0;
    public final pn z0;

    public yf1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new ik6();
        this.n0 = new ik6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new pn(S0);
        this.A0 = new HashMap();
        this.D0 = new mf1(this);
        this.F0 = new ArrayList();
        this.G0 = new ik6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new xf1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        n05 n05Var = this.glassEngine;
        n05Var.a = new df1(this);
        n05Var.d = new y05(hl.M(48.0f));
        k15 k15Var = new k15();
        this.a = k15Var;
        ll0 ll0Var = new ll0(k15Var, k15Var, k15Var);
        this.b = ll0Var;
        ll0Var.j = this.glassEngine;
        if (Build.VERSION.SDK_INT < 31 || !qia.f()) {
            this.d = null;
            this.e = 0;
            ll0 ll0Var2 = new ll0(k15Var, k15Var, k15Var);
            this.c = ll0Var2;
            ll0Var2.j = this.glassEngine;
        } else {
            gr3 gr3Var = new gr3(false);
            this.d = gr3Var;
            this.glassEngine.a(gr3Var);
            j15 j15Var = new j15(k15Var);
            j15Var.d = gr3Var;
            j15Var.e = -3;
            j15Var.f = k15Var;
            if (oa6.e(262144)) {
                j15 j15Var2 = new j15(k15Var);
                j15Var2.d = gr3Var;
                j15Var2.e = -2;
                j15Var2.f = k15Var;
                ll0 ll0Var3 = new ll0(j15Var2, j15Var2, j15Var2);
                this.c = ll0Var3;
                ll0Var3.j = this.glassEngine;
                int M = oa6.e(262144) ? hl.M(8.0f) : hl.M(48.0f);
                ll0Var3.d = M;
                ll0Var3.e = M;
                ll0Var3.k = true;
                this.e = 0;
            } else {
                ll0 ll0Var4 = new ll0(j15Var, j15Var, j15Var);
                this.c = ll0Var4;
                ll0Var4.j = this.glassEngine;
                int M2 = oa6.e(262144) ? hl.M(8.0f) : hl.M(48.0f);
                ll0Var4.d = M2;
                ll0Var4.e = M2;
                this.e = hl.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static vv8 O0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (gn2 gn2Var : (gn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gn2.class)) {
            if (gn2Var != null) {
                Drawable drawable = gn2Var.c;
                if (drawable instanceof vv8) {
                    return (vv8) drawable;
                }
            }
        }
        return null;
    }

    public static void c1(int i, a77 a77Var) {
        if (a77Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = a77Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = a77Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            a77Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = xd6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        a77Var.h5();
    }

    public static CharSequence e1(SpannableStringBuilder spannableStringBuilder) {
        int t = hl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            xk1.j();
            spannableStringBuilder.setSpan(xk1.g(hl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final a77 H0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        a77 a77Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                a77Var = null;
                break;
            }
            a77Var = (a77) arrayList2.get(i);
            if (a77Var != null && a77Var.U == 1 && a77Var.J0 == j) {
                break;
            }
            i++;
        }
        if (a77Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((a77) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ed4.g(e, true);
            }
            a77Var = new a77(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        a77Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            a77Var.J0 = -1L;
        } else {
            a77Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a77.D5(xd6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new xz(b2)).distinct().map(new ef1(this, b)).filter(new eh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            vv8 O0 = O0(a77Var.v);
            if (O0 == null) {
                O0 = new vv8(xd6.M0(z ? 2131750993 : 2131750992, null));
                Typeface o = hl.o();
                hn hnVar = O0.a;
                hnVar.x(o);
                hnVar.w(hl.M(10.0f));
                if (O0.c != -1) {
                    O0.c = -1;
                    O0.invalidateSelf();
                }
                O0.a(503316480);
            } else {
                O0.a.t(xd6.M0(z ? 2131750993 : 2131750992, null), false, true);
            }
            O0.setBounds(0, 0, O0.getIntrinsicWidth(), hl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new gn2(0, O0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        a77Var.v = spannableStringBuilder;
        a77 a77Var2 = arrayList.size() > 0 ? (a77) b00.g(1, arrayList) : null;
        if (a77Var2 != null) {
            long j3 = a77Var2.T;
            ik6 ik6Var = this.G0;
            if (!ik6Var.d(j3)) {
                long j4 = a77Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                ik6Var.k(j4, Integer.valueOf(i2));
            }
            a77Var.m1 = ((Integer) ik6Var.f(a77Var2.T)).intValue();
        }
        return a77Var;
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
    public final void I0(Bundle bundle, long j) {
        TLRPC.Chat chat = this.f;
        if (!chat.megagroup || this.v0 == null || !gd2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (a77.B1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void J0(a77 a77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(R.string.AppName, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        if (a77Var.D == 3) {
            idVar.U = xd6.M0(2131747901, null);
        } else {
            idVar.U = xd6.a0(null, null, 2131747928, a77Var.F0().mime_type);
        }
        showDialog(idVar);
    }

    public final void K0(boolean z) {
        zr zrVar = this.y;
        if (zrVar == null || this.k0) {
            return;
        }
        int K0 = zrVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            W0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (qu6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (qu6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L0(View view, float f, float f2) {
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
        TLRPC.User X1;
        yf1 yf1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        a77 messageObject = view instanceof fc2 ? ((fc2) view).getMessageObject() : view instanceof fl1 ? ((fl1) view).getMessageObject() : null;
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
                if (a77.Q4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.s4() || messageObject.J2()) {
                    num = 5;
                    TLRPC.InputStickerSet j1 = a77.j1(messageObject.k);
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
                            boolean z2 = g11.a;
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.I3() || a77.K4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            zc4 fileLoader = yf1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (zc4.N(message2, false, true).exists()) {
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
            yf1Var.Z = messageObject;
            if (yf1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            a77 a77Var = messageObject;
            TLRPC.Chat chat = yf1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        ev5 ev5Var = new ev5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, gd2.V(chat));
                        ev5Var.e2 = false;
                        ev5Var.show();
                        return true;
                    }
                }
                yf1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != yf1Var.getMessagesController().M3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof fl1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = yf1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(yf1Var.getThemedColor(xrb.xj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, hl.M(10.0f), hl.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) xd6.M0(2131750952, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) xd6.M0(2131752484, null));
                        spannableStringBuilder.setSpan(new b31(yf1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        w21 I = e31.b0(yf1Var).I(R.raw.msg_antispam, xd6.M0(2131752427, null), hl.H2(xd6.M0(2131752428, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    b00.s(null, 2131745938, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            a77 a77Var2 = yf1Var.Z;
            if (a77Var2.D == 0 || a77Var2.z != null) {
                b00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = yf1Var.Z.L1;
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
                            showDialog(new p8b(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        pf5 pf5Var = new pf5(chat.id, 0);
                        TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            pf5Var.i0(N0);
                            yf1Var.presentFragment(pf5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && gd2.y(13, chat)) {
                        ij2 ij2Var = new ij2(yf1Var.getParentActivity(), chat);
                        ij2Var.v1 = new if1(yf1Var);
                        yf1Var.showDialog(ij2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = yf1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && a77.M3(messageMedia.webpage.document)) {
                    b00.t(null, 2131745650, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    b00.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(xd6.M0(2131745651, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(xd6.M0(2131745179, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        b00.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(xd6.M0(2131745651, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(xd6.M0(2131745179, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        b00.t(null, 2131745649, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(xd6.M0(2131745651, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(xd6.M0(2131745179, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = yf1Var.Z.k;
                        if (a77.n1(message3) == null || !a77.E3(a77.n1(message3).document)) {
                            arrayList.add(xd6.M0(2131754362, null));
                        } else {
                            arrayList.add(xd6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = yf1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? ef7.s1(yf1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != wec.h(yf1Var.currentAccount).e() && wv2.r(yf1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            b00.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(yf1Var.Z.k.media.phone_number)) {
                            b00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(xd6.M0(2131752607, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (a77.K4(yf1Var.Z.k)) {
                b00.t(null, 2131745649, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(xd6.M0(2131745179, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (yf1Var.Z.I3()) {
                    b00.t(null, 2131745631, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(xd6.M0(2131745179, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (yf1Var.Z.F0() != null) {
                        if (a77.M3(yf1Var.Z.F0())) {
                            str2 = null;
                            b00.t(null, 2131745650, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        b00.t(str2, 2131745651, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(xd6.M0(2131745179, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        b00.t(null, 2131745649, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            ff1 ff1Var = new ff1(yf1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (gd2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = a77Var.k) != null && message.from_id != null && (X1 = yf1Var.getMessagesController().X1(Long.valueOf(yf1Var.Z.k.from_id.user_id))) != null && !jfc.D(X1)) {
                    yf1Var.getMessagesController().K0(chat, X1, new hu0(yf1Var, arrayList, arrayList3, arrayList2, ff1Var, (byte) 2));
                    return true;
                }
            }
            ff1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        yf1Var.Z = messageObject;
        if (yf1Var.getParentActivity() != null) {
        }
    }

    public final TextureView M0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            zc zcVar = new zc((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = zcVar;
            zcVar.setOutlineProvider(new yi((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ix ixVar = new ix(getParentActivity());
            this.f0 = ixVar;
            ixVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, rwe.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, rwe.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            wf1 wf1Var = this.Y;
            zc zcVar2 = this.e0;
            int i = hl.u;
            wf1Var.addView(zcVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void N0() {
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
            a77 a77Var = (a77) arrayList4.get(i);
            long j = (a77Var == null || (tL_channelAdminLogEvent2 = a77Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (a77Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                a77Var.m1 = i2;
            }
            int i3 = i + 1;
            a77 a77Var2 = i3 < arrayList4.size() ? (a77) arrayList4.get(i3) : null;
            long j2 = (a77Var2 == null || (tL_channelAdminLogEvent = a77Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(a77Var);
            } else {
                arrayList2.add(a77Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = a77Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((a77) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((a77) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    a77 a77Var3 = (a77) b00.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(a77Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            c1(0, (a77) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        c1(arrayList3.size() - 1, a77Var3);
                        arrayList2.add(a77Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = a77Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        a77Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = a77Var.T;
                    a77 H0 = H0(j3, a77Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(H0);
                }
                if (!arrayList6.isEmpty()) {
                    a77 a77Var4 = (a77) b00.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(H0(a77Var4.T, a77Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void P0(boolean z) {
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
            this.S.addListener(new lb1((Object) this, (byte) 2));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void Q0(int i) {
        gr3 gr3Var;
        if (Build.VERSION.SDK_INT < 31 || (gr3Var = this.d) == null) {
            return;
        }
        if (uxd.a(i, 4)) {
            x05 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            gr3Var.h(e);
        }
        wf1 wf1Var = this.Y;
        Objects.requireNonNull(wf1Var);
        gr3Var.e(new mr0(wf1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [a77, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
    public final void R0(int i, ArrayList arrayList, Integer num) {
        TLRPC.Chat M0;
        File file;
        TLRPC.User X1;
        if (this.Z == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        kf1 kf1Var = this.H0;
        if (kf1Var != null) {
            kf1Var.dismiss();
        }
        a77 a77Var = this.Z;
        if (a77Var != null) {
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
                    String str = a77Var.k.attachPath;
                    if (str != null && str.length() > 0 && !dp1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        zc4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = zc4.N(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || g11.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.g0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = a77Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        zc4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File N = zc4.N(message2, false, true);
                        if (N.exists()) {
                            file = N;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            zr zrVar = this.y;
                            if (zrVar != null) {
                                if (zrVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    ba9 ba9Var = (ba9) this.w.L(K0);
                                    if (ba9Var != null) {
                                        this.j0 = ba9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            wrb u = xrb.u(file, this.Z.I0(), null, true);
                            if (u != null) {
                                presentFragment(new nub(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = xd6.M0(R.string.AppName, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M02;
                                idVar.U = xd6.M0(2131748946, null);
                                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                showDialog(idVar);
                            }
                        } else if (xd6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = xd6.M0(R.string.AppName, null);
                            id idVar2 = alertDialog$Builder2.a;
                            idVar2.S = M03;
                            idVar2.U = xd6.M0(2131748947, null);
                            alertDialog$Builder2.j(xd6.M0(2131747550, null), null);
                            showDialog(idVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = a77Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !dp1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        zc4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = zc4.N(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131745179, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new p8b(getParentActivity(), this, a77.j1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !g11.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = zc4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.S0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !dp1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    zc4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = zc4.N(message4, false, true).toString();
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
                            ef7.s1(this.currentAccount).E4(this.Z, a77Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new mu2(bundle));
                                    break;
                                case 16:
                                    hl.g(a77Var.k.media.phone_number);
                                    e31.b0(this).i(xd6.M0(2131747014, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(ig3.n(this.a0.peer)));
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
                                                getMessagesController().a5(chat.id, X12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new a31(this, X12, (byte) 18));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.Z.L1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new cf1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new gf1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && e31.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                e31.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = a77Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !dp1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        zc4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = zc4.N(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || g11.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.g0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long Z0 = a77Var.Z0();
                if (0 != Z0) {
                    if (Z0 > 0) {
                        TLRPC.User X13 = ef7.s1(this.currentAccount).X1(Long.valueOf(Z0));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) wv2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (Z0 < 0 && (M0 = ef7.s1(this.currentAccount).M0(Long.valueOf(-Z0))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(a77Var.v)) {
                    spannableStringBuilder.append((CharSequence) a77Var.k.message);
                } else {
                    spannableStringBuilder.append(a77Var.v);
                }
                hl.g(spannableStringBuilder);
                e31.b0(this).i(xd6.M0(2131748335, null)).j();
            }
            this.Z = r8;
            this.a0 = r8;
        }
    }

    public final void S0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(hl.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        vsb.h(xrb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), rwe.o(-1, 8));
            } else {
                a8 a8Var = new a8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                a8Var.setMinimumWidth(hl.M(200.0f));
                a8Var.j((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    a8Var.d(getThemedColor(xrb.q7), getThemedColor(xrb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8Var.setOnClickListener(new jf((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        jf1 jf1Var = new jf1(this, this.Y.getContext(), (byte) 0);
        jf1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        jf1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        kf1 kf1Var = new kf1(this, jf1Var);
        this.H0 = kf1Var;
        kf1Var.e = true;
        kf1Var.c = (short) 220;
        kf1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        jf1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - jf1Var.getMeasuredWidth()) + rect.left) - hl.M(28.0f);
        if (left < hl.M(6.0f)) {
            left = hl.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - hl.M(6.0f)) - jf1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - hl.M(6.0f)) - jf1Var.getMeasuredWidth();
        }
        if (hl.P1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = hl.M(48.0f) + jf1Var.getMeasuredHeight();
        int Q = this.Y.Q();
        if (Q > hl.M(20.0f)) {
            height += Q;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > hl.M(240.0f)) {
                i += hl.M(240.0f) - M;
            }
            if (i < this.w.getY() + hl.M(24.0f)) {
                i = (int) (this.w.getY() + hl.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - hl.M(8.0f)) {
                    i = i3 - hl.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : hl.m;
        }
        jf1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void T0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().j4(tL_channels_channelParticipants.users, false);
            getMessagesController().c4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                lf1 lf1Var = new lf1();
                lf1Var.user_id = getMessagesController().M3;
                lf1Var.peer = getMessagesController().y1(lf1Var.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new cf1(this, (byte) 1));
                }
                this.v0.add(0, lf1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof jb) {
                ((jb) dialog).a1(this.v0);
            }
        }
    }

    public final void U0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        a77 a77Var;
        int i = 0;
        this.E0.N = false;
        Z0(false);
        ef7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ef7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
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
            ik6 ik6Var = this.m0;
            if (ik6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                a77 a77Var2 = new a77(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (a77Var2.U >= 0) {
                    ik6Var.k(tL_channelAdminLogEvent.id, a77Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            a77 a77Var3 = (a77) arrayList.get(size);
            if (a77Var3 != null && a77Var3.U != 0 && a77Var3.L1() >= 0) {
                this.n0.k(a77Var3.L1(), a77Var3);
            }
            if (a77Var3 != null && (message = a77Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            a77Var = null;
                            break;
                        }
                        if (size != i3) {
                            a77Var = (a77) arrayList.get(i3);
                            if (a77Var.U != 1 && a77Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (a77Var != null) {
                        a77Var3.C = a77Var;
                    }
                }
                arrayList2.add(a77Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            qu6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new gf1(this, b), getClassGuid(), null);
        }
        N0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        hl.U3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        vf1 vf1Var = this.F;
        if (vf1Var != null) {
            vf1Var.f();
        }
        r7 r7Var = this.O;
        if (r7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        Z0(false);
        ef7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ef7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            ik6 ik6Var = this.m0;
            if (ik6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                a77 a77Var = new a77(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (a77Var.U >= 0 && (((tL_channelAdminLogEvent = a77Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !ik6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, a77Var);
                    ik6Var.k(tL_channelAdminLogEvent2.id, a77Var);
                    z = true;
                }
            }
        }
        if (this.F == null || !z) {
            return;
        }
        N0();
        this.F.f();
    }

    public final void W0(boolean z) {
        vf1 vf1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                hl.U3(frameLayout, true, 0.3f, true, true);
                this.I.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.m0.b();
            arrayList.clear();
            this.o0.clear();
            N0();
        }
        this.t0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ef7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ef7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        f1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new cf1(this, (byte) 3));
        if (!z || (vf1Var = this.F) == null) {
            return;
        }
        vf1Var.f();
    }

    public final void X0() {
        if (this.w == null || this.p0.isEmpty()) {
            return;
        }
        this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    public final void Y0() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ef7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ef7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new cf1(this, b));
    }

    public final void Z0(boolean z) {
        fu fuVar = this.w;
        if (fuVar == null || this.y == null || fuVar.getChildCount() <= 0) {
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
            this.N0 = view instanceof fc2 ? ((fc2) view).getMessageObject().T : view instanceof fl1 ? ((fl1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    public final int a1(a77 a77Var) {
        fc2 fc2Var = this.K0;
        if (fc2Var != null) {
            fc2Var.ud = 0;
            fc2Var.vd = null;
        }
        return 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.wf));
        hashSet.add(Integer.valueOf(xrb.vf));
        hashSet.add(Integer.valueOf(xrb.Gc));
        hashSet.add(Integer.valueOf(xrb.hf));
        hashSet.add(Integer.valueOf(xrb.Ic));
        hashSet.add(Integer.valueOf(xrb.Hc));
        hashSet.add(Integer.valueOf(xrb.kf));
        hashSet.add(Integer.valueOf(xrb.jf));
        hashSet.add(Integer.valueOf(xrb.md));
        hashSet.add(Integer.valueOf(xrb.af));
        hashSet.add(Integer.valueOf(xrb.ld));
        hashSet.add(Integer.valueOf(xrb.Ze));
        hashSet.add(Integer.valueOf(xrb.Hb));
        hashSet.add(Integer.valueOf(xrb.Fc));
        hashSet.add(Integer.valueOf(xrb.Gb));
        hashSet.add(Integer.valueOf(xrb.Ec));
        hashSet.add(Integer.valueOf(xrb.Rb));
        hashSet.add(Integer.valueOf(xrb.Ld));
        hashSet.add(Integer.valueOf(xrb.Be));
        hashSet.add(Integer.valueOf(xrb.Cc));
        hashSet.add(Integer.valueOf(xrb.Ae));
        hashSet.add(Integer.valueOf(xrb.Bc));
        hashSet.add(Integer.valueOf(xrb.ze));
        hashSet.add(Integer.valueOf(xrb.Ac));
        hashSet.add(Integer.valueOf(xrb.ye));
        hashSet.add(Integer.valueOf(xrb.zc));
        hashSet.add(Integer.valueOf(xrb.xe));
        hashSet.add(Integer.valueOf(xrb.yc));
        hashSet.add(Integer.valueOf(xrb.we));
        hashSet.add(Integer.valueOf(xrb.xc));
        hashSet.add(Integer.valueOf(xrb.ve));
        hashSet.add(Integer.valueOf(xrb.wc));
        hashSet.add(Integer.valueOf(xrb.ue));
        hashSet.add(Integer.valueOf(xrb.vc));
        hashSet.add(Integer.valueOf(xrb.te));
        hashSet.add(Integer.valueOf(xrb.uc));
        hashSet.add(Integer.valueOf(xrb.se));
        hashSet.add(Integer.valueOf(xrb.tc));
        hashSet.add(Integer.valueOf(xrb.re));
        hashSet.add(Integer.valueOf(xrb.sc));
        hashSet.add(Integer.valueOf(xrb.qe));
        hashSet.add(Integer.valueOf(xrb.rc));
        hashSet.add(Integer.valueOf(xrb.pe));
        hashSet.add(Integer.valueOf(xrb.qc));
        hashSet.add(Integer.valueOf(xrb.me));
        hashSet.add(Integer.valueOf(xrb.oe));
        hashSet.add(Integer.valueOf(xrb.ne));
        hashSet.add(Integer.valueOf(xrb.le));
        hashSet.add(Integer.valueOf(xrb.mc));
        hashSet.add(Integer.valueOf(xrb.ke));
        hashSet.add(Integer.valueOf(xrb.lc));
        hashSet.add(Integer.valueOf(xrb.je));
        hashSet.add(Integer.valueOf(xrb.kc));
        hashSet.add(Integer.valueOf(xrb.ie));
        hashSet.add(Integer.valueOf(xrb.cc));
        hashSet.add(Integer.valueOf(xrb.ge));
        hashSet.add(Integer.valueOf(xrb.ec));
        hashSet.add(Integer.valueOf(xrb.fe));
        hashSet.add(Integer.valueOf(xrb.jc));
        hashSet.add(Integer.valueOf(xrb.ee));
        hashSet.add(Integer.valueOf(xrb.be));
        hashSet.add(Integer.valueOf(xrb.ic));
        hashSet.add(Integer.valueOf(xrb.ae));
        hashSet.add(Integer.valueOf(xrb.hc));
        hashSet.add(Integer.valueOf(xrb.Zd));
        hashSet.add(Integer.valueOf(xrb.Yd));
        hashSet.add(Integer.valueOf(xrb.Yb));
        hashSet.add(Integer.valueOf(xrb.Ud));
        hashSet.add(Integer.valueOf(xrb.Xb));
        hashSet.add(Integer.valueOf(xrb.Td));
        hashSet.add(Integer.valueOf(xrb.Sd));
        hashSet.add(Integer.valueOf(xrb.Wb));
        hashSet.add(Integer.valueOf(xrb.Rd));
        hashSet.add(Integer.valueOf(xrb.Vb));
        hashSet.add(Integer.valueOf(xrb.Qd));
        hashSet.add(Integer.valueOf(xrb.Ub));
        hashSet.add(Integer.valueOf(xrb.Pd));
        hashSet.add(Integer.valueOf(xrb.Od));
        hashSet.add(Integer.valueOf(xrb.Md));
        hashSet.add(Integer.valueOf(xrb.Id));
        hashSet.add(Integer.valueOf(xrb.Qb));
        hashSet.add(Integer.valueOf(xrb.Hd));
        hashSet.add(Integer.valueOf(xrb.Pb));
        hashSet.add(Integer.valueOf(xrb.Fd));
        hashSet.add(Integer.valueOf(xrb.Ed));
        hashSet.add(Integer.valueOf(xrb.Dd));
        hashSet.add(Integer.valueOf(xrb.Cd));
        hashSet.add(Integer.valueOf(xrb.Ob));
        hashSet.add(Integer.valueOf(xrb.Bd));
        hashSet.add(Integer.valueOf(xrb.Ad));
        hashSet.add(Integer.valueOf(xrb.zd));
        hashSet.add(Integer.valueOf(xrb.xd));
        hashSet.add(Integer.valueOf(xrb.wd));
        hashSet.add(Integer.valueOf(xrb.qa));
        hashSet.add(Integer.valueOf(xrb.r7));
        hashSet.add(Integer.valueOf(xrb.zb));
        hashSet.add(Integer.valueOf(xrb.vd));
        hashSet.add(Integer.valueOf(xrb.ud));
        hashSet.add(Integer.valueOf(xrb.Nb));
        hashSet.add(Integer.valueOf(xrb.Mb));
        hashSet.add(Integer.valueOf(xrb.td));
        hashSet.add(Integer.valueOf(xrb.sd));
        hashSet.add(Integer.valueOf(xrb.rd));
        hashSet.add(Integer.valueOf(xrb.Lb));
        hashSet.add(Integer.valueOf(xrb.Kb));
        hashSet.add(Integer.valueOf(xrb.qd));
        hashSet.add(Integer.valueOf(xrb.pd));
        hashSet.add(Integer.valueOf(xrb.od));
        hashSet.add(Integer.valueOf(xrb.Jb));
        hashSet.add(Integer.valueOf(xrb.Ib));
        hashSet.add(Integer.valueOf(xrb.jd));
        hashSet.add(Integer.valueOf(xrb.Db));
        hashSet.add(Integer.valueOf(xrb.Cb));
        hashSet.add(Integer.valueOf(xrb.Bb));
        hashSet.add(Integer.valueOf(xrb.Ab));
        hashSet.add(Integer.valueOf(xrb.Yc));
        hashSet.add(Integer.valueOf(xrb.Xc));
        hashSet.add(Integer.valueOf(xrb.Wc));
        hashSet.add(Integer.valueOf(xrb.Vc));
        hashSet.add(Integer.valueOf(xrb.dd));
        hashSet.add(Integer.valueOf(xrb.cd));
        hashSet.add(Integer.valueOf(xrb.bd));
        hashSet.add(Integer.valueOf(xrb.ad));
        hashSet.add(Integer.valueOf(xrb.sb));
        hashSet.add(Integer.valueOf(xrb.wb));
        hashSet.add(Integer.valueOf(xrb.vb));
        hashSet.add(Integer.valueOf(xrb.ub));
        hashSet.add(Integer.valueOf(xrb.rb));
        hashSet.add(Integer.valueOf(xrb.tb));
        hashSet.add(Integer.valueOf(xrb.ta));
        hashSet.add(Integer.valueOf(xrb.Uc));
        hashSet.add(Integer.valueOf(xrb.ra));
        hashSet.add(Integer.valueOf(xrb.o8));
        hashSet.add(Integer.valueOf(xrb.n8));
        hashSet.add(Integer.valueOf(xrb.m8));
        hashSet.add(Integer.valueOf(xrb.l8));
        hashSet.add(Integer.valueOf(xrb.k8));
        hashSet.add(Integer.valueOf(xrb.j8));
        hashSet.add(Integer.valueOf(xrb.i8));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.B8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[LOOP:1: B:31:0x0096->B:42:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(a77 a77Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        a77 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                vf1 vf1Var = this.F;
                int i3 = vf1Var.f;
                if (K0 >= i3 && K0 < vf1Var.h) {
                    a77 a77Var2 = (a77) arrayList.get(K0 - i3);
                    if (a77Var2.U != 1 && a77Var2.L1() != 0 && !a77Var2.q4()) {
                        i2 = K0 - this.F.f;
                        i = (a77Var2.L1() < a77Var.L1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(a77Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            gf1 gf1Var = this.J0;
                            if (gf1Var != null) {
                                hl.r(gf1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = a77Var.L1();
                            int indexOf2 = arrayList.indexOf(a77Var) + this.F.f;
                            h1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof fc2) {
                                    a77 messageObject2 = ((fc2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.L1() == a77Var.L1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        a1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-hl.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.z0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof fl1) && (messageObject = ((fl1) childAt).getMessageObject()) != null && messageObject.L1() == a77Var.L1()) {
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
                                fc2 fc2Var = this.K0;
                                if (fc2Var == null) {
                                    fc2Var = new fc2(getParentActivity(), this.currentAccount);
                                    this.K0 = fc2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                fc2Var.f6 = chat != null;
                                fc2Var.k6 = gd2.T(chat) && chat.megagroup;
                                r0 = this.K0.r0(a77Var, null, false);
                            }
                            int max = Math.max(-hl.M(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            a1(a77Var);
                            xf1 xf1Var = this.M0;
                            xf1Var.a = a77Var;
                            xf1Var.e = max;
                            my6 my6Var = this.E;
                            my6Var.b = i;
                            xf1Var.b = indexOf2;
                            xf1Var.d = max;
                            xf1Var.c = false;
                            my6Var.k(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(a77Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new fc2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        xrb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!hl.P1());
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        m82 m82Var = new m82(context, null, false, null);
        this.J = m82Var;
        ps1 ps1Var = m82Var.h;
        if (ps1Var != null) {
            ps1Var.setTextSizePx(hl.M(17.5f));
        }
        ps1 ps1Var2 = m82Var.r;
        if (ps1Var2 != null) {
            ps1Var2.setTextSizePx(hl.M(13.5f));
        }
        m82Var.m0 = true;
        this.J.setOccupyStatusBar(!hl.P1());
        this.actionBar.addView(this.J, 0, rwe.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.t().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, b2);
        this.O = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        m82 m82Var2 = this.J;
        TLRPC.Chat chat = this.f;
        m82Var2.setTitle(chat.title);
        this.J.setSubtitle(xd6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        of1 of1Var = new of1(this, context);
        this.fragmentView = of1Var;
        this.Y = of1Var;
        of1Var.setOccupyStatusBar(!hl.P1());
        this.Y.U(xrb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        ql0 o = cyd.o(this.resourceProvider);
        ll0 ll0Var = this.c;
        aVar.P(ll0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, rwe.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new by9(this.M, this.Y, hl.M(12.0f), xrb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, rwe.t(54, 54, 17, 16, 20, 16, -4));
        byte b3 = 14;
        xb xbVar = new xb(context, b3);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = xrb.Zc;
        vsb.X(xbVar2, i2, null);
        this.M.setPadding(hl.M(8.0f), hl.M(5.0f), hl.M(8.0f), hl.M(5.0f));
        this.K.addView(this.M, rwe.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, rwe.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        fu fuVar = new fu((byte) 5, context, (Object) this);
        this.w = fuVar;
        fuVar.setOnItemClickListener(new al6(this, b3));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        fu fuVar2 = this.w;
        vf1 vf1Var = new vf1(this, context);
        this.F = vf1Var;
        fuVar2.setAdapter(vf1Var);
        this.w.setClipToPadding(false);
        fu fuVar3 = this.w;
        int i3 = hl.m;
        int i4 = this.e;
        fuVar3.setPadding(0, hl.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, hl.M(60.0f) + i4 + hl.n);
        fu fuVar4 = this.w;
        pf1 pf1Var = new pf1(this, this.w, this.resourceProvider);
        this.E0 = pf1Var;
        fuVar4.setItemAnimator(pf1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        zr zrVar = new zr(this);
        this.y = zrVar;
        zrVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        my6 my6Var = new my6(this.w, this.y);
        this.E = my6Var;
        my6Var.n = new df1(this);
        my6Var.r = this.M0;
        this.Y.addView(this.w, rwe.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        mz1 mz1Var = new mz1(context);
        this.X = mz1Var;
        mz1Var.setup(this.b);
        this.X.setFadeZoneTop(hl.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.m);
        this.X.setFadeHeightTop(hl.M(60.0f));
        this.X.setFadeZoneBottom(hl.M(7.0f) + hl.M(44.0f) + hl.M(9.0f) + hl.n);
        this.X.setFadeHeightBottom(hl.M(60.0f));
        this.Y.addView(this.X, rwe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, rwe.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new by9(this.r, this.Y, hl.M(18.0f), xrb.f2));
        this.n.addView(this.r, rwe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(hl.M(28.0f));
        this.s.setProgressColor(xrb.w0(null, i2, false));
        this.n.addView(this.s, rwe.e(32, 32, 17));
        fl1 fl1Var = new fl1(context);
        this.N = fl1Var;
        fl1Var.setAlpha(0.0f);
        final byte b4 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, rwe.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        trb trbVar = this.resourceProvider;
        iv1 iv1Var = new iv1(context, trbVar, cyd.b(trbVar), ll0Var);
        this.H = iv1Var;
        iv1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-hl.n);
        this.H.c(4, true, false);
        iv1 iv1Var2 = this.H;
        jl0 c = iv1Var2.n.c(iv1Var2, null, false);
        c.q(iv1Var2.r);
        tn8.r(c, hl.M(22.0f), 6.0f);
        iv1Var2.w = c;
        this.Y.addView(this.H, rwe.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: hf1
            public final /* synthetic */ yf1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b;
                yf1 yf1Var = this.b;
                switch (b5) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            jbVar.a1(yf1Var.v0);
                            jbVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        id idVar = alertDialog$Builder.a;
                        if (z) {
                            idVar.U = hl.T2(xd6.M0(2131750934, null));
                        } else {
                            idVar.U = hl.T2(xd6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.S = xd6.M0(2131750932, null);
                        yf1Var.showDialog(idVar);
                        break;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            hl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) jj.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(hl.o());
        vsb.X(this.G, xrb.sf, null);
        this.G.setText(xd6.M0(2131745703, null));
        this.G.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, rwe.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: hf1
            public final /* synthetic */ yf1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b2;
                yf1 yf1Var = this.b;
                switch (b5) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            jbVar.a1(yf1Var.v0);
                            jbVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        id idVar = alertDialog$Builder.a;
                        if (z) {
                            idVar.U = hl.T2(xd6.M0(2131750934, null));
                        } else {
                            idVar.U = hl.T2(xd6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.S = xd6.M0(2131750932, null);
                        yf1Var.showDialog(idVar);
                        break;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            hl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) jj.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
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
        this.b0.setPadding(0, hl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, rwe.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        vsb.s(this.c0, xrb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, rwe.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: hf1
            public final /* synthetic */ yf1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b4;
                yf1 yf1Var = this.b;
                switch (b5) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            jbVar.a1(yf1Var.v0);
                            jbVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        id idVar = alertDialog$Builder.a;
                        if (z) {
                            idVar.U = hl.T2(xd6.M0(2131750934, null));
                        } else {
                            idVar.U = hl.T2(xd6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.S = xd6.M0(2131750932, null);
                        yf1Var.showDialog(idVar);
                        break;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            hl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) jj.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        xpa xpaVar = new xpa(context);
        this.d0 = xpaVar;
        vsb.W(xpaVar, xrb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(hl.o());
        this.b0.addView(this.d0, rwe.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            hl.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            hl.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        fu fuVar5 = this.w;
        fuVar5.X1 = true;
        fuVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(hl.M(51.0f));
        this.Y.addView(this.x, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        f1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ef7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        ev5 ev5Var = new ev5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, gd2.T(chat));
        ev5Var.d2 = new nf1(this);
        ev5Var.show();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc2 fc2Var;
        a77 messageObject;
        fc2 fc2Var2;
        a77 messageObject2;
        fc2 fc2Var3;
        a77 messageObject3;
        boolean z;
        if (i == lq7.l4) {
            fu fuVar = this.w;
            if (fuVar != null) {
                fuVar.k1();
                return;
            }
            return;
        }
        if (i != lq7.h2) {
            if (i == lq7.f2 || i == lq7.g2) {
                fu fuVar2 = this.w;
                if (fuVar2 != null) {
                    int childCount = fuVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof fc2) && (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) != null) {
                            if (a77.Q4(messageObject.k) || messageObject.I3()) {
                                fc2Var.R3(false, true, false);
                            } else if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                fc2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != lq7.e2) {
                if (i != lq7.C4 || this.fragmentView == null) {
                    return;
                }
                this.Y.U(xrb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.k1();
                return;
            }
            Integer num = (Integer) objArr[0];
            fu fuVar3 = this.w;
            if (fuVar3 != null) {
                int childCount2 = fuVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof fc2) && (messageObject2 = (fc2Var2 = (fc2) childAt2).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                        a77 a77Var = MediaController.z().v0;
                        if (a77Var != null) {
                            messageObject2.b0 = a77Var.b0;
                            messageObject2.i0 = a77Var.i0;
                            messageObject2.j0 = a77Var.j0;
                            fc2Var2.W3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((a77) objArr[0]).g4()) {
            MediaController.z().s0(M0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof fc2) {
                    fc2 fc2Var4 = (fc2) childAt3;
                    a77 messageObject4 = fc2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                        ImageReceiver photoImage = fc2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(fc2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                a77 a77Var2 = MediaController.z().v0;
                if (z) {
                    MediaController.z().m0(true);
                } else {
                    this.e0.setTranslationY((-hl.u) - 100);
                    this.fragmentView.invalidate();
                    if (a77Var2 != null && a77Var2.g4() && (this.W || MediaController.z().I0 != null)) {
                        MediaController.z().m0(false);
                    }
                }
            }
        }
        fu fuVar4 = this.w;
        if (fuVar4 != null) {
            int childCount4 = fuVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof fc2) && (messageObject3 = (fc2Var3 = (fc2) childAt4).getMessageObject()) != null) {
                    if (a77.Q4(messageObject3.k) || messageObject3.I3()) {
                        fc2Var3.R3(false, true, false);
                    } else if (messageObject3.g4()) {
                        fc2Var3.p0(null, false);
                        if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.F5();
                            fc2Var3.invalidate();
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

    public final void f1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(hl.M(8.0f), hl.M(3.0f), hl.M(8.0f), hl.M(3.0f));
            this.M.setText(hl.T2(xd6.M0(2131747924, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(hl.M(8.0f), hl.M(3.0f), hl.M(8.0f), hl.M(3.0f));
            this.M.setText(hl.T2(xd6.M0(2131747923, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        boolean z = this.f.megagroup;
        xb xbVar = this.M;
        if (z) {
            SpannableStringBuilder T2 = hl.T2(xd6.M0(2131750969, null));
            e1(T2);
            xbVar.setText(T2);
        } else {
            SpannableStringBuilder T22 = hl.T2(xd6.M0(2131750968, null));
            e1(T22);
            xbVar.setText(T22);
        }
    }

    public final void g1() {
        fu fuVar = this.w;
        if (fuVar == null) {
            return;
        }
        int childCount = fuVar.getChildCount();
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
            if (childAt instanceof nc2) {
                nc2 nc2Var = (nc2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                nc2Var.f = y;
                nc2Var.h = backgroundSizeY;
            } else if (childAt instanceof fc2) {
                fc2 fc2Var = (fc2) childAt;
                int top = fc2Var.getTop();
                fc2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = fc2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                fc2Var.D3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - hl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                a77 messageObject = fc2Var.getMessageObject();
                if (this.e0 != null && messageObject.g4() && MediaController.z().H(messageObject)) {
                    ImageReceiver photoImage = fc2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof fl1) {
                fl1 fl1Var = (fl1) childAt;
                fl1Var.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (fl1Var.S()) {
                    fl1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof fc2) || (childAt instanceof fl1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                pf1 pf1Var = this.E0;
                if ((pf1Var == null || (!pf1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof fl1) && ((fl1) childAt).getMessageObject().l0) {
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
        zc zcVar = this.e0;
        if (zcVar != null) {
            if (z2) {
                MediaController.z().m0(true);
            } else {
                zcVar.setTranslationY((-hl.u) - 100);
                this.fragmentView.invalidate();
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null && a77Var.g4() && this.W) {
                    MediaController.z().m0(false);
                }
            }
        }
        if (view != null) {
            this.N.i0((view instanceof fc2 ? ((fc2) view).getMessageObject() : ((fl1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof fc2) && !(view3 instanceof fl1)) {
            z = true;
        }
        this.R = z;
        if (view2 == null) {
            P0(true);
            this.N.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.R) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            P0(!this.R);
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

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ee));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        arrayList.add(new xsb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.A8));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Sb));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nd));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Tb));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vd));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zb));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wd));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ac));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.nc));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pc));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.oc));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.gf));
        arrayList.add(new xsb(this.w, 131072, new Class[]{lf2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (wsb) null, xrb.xf));
        View view = this.r;
        int i = xrb.cd;
        arrayList.add(new xsb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        return arrayList;
    }

    public final void h1() {
        fu fuVar = this.w;
        if (fuVar != null) {
            int childCount = fuVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    a77 messageObject = fc2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.y()) {
                            fc2Var.setDrawSelectionBackground(false);
                            fc2Var.m3(false, true);
                            fc2Var.o3(false, false, true);
                        }
                        fc2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            gf1 gf1Var = this.J0;
                            if (gf1Var != null) {
                                hl.r(gf1Var);
                            }
                            gf1 gf1Var2 = new gf1(this, b);
                            this.J0 = gf1Var2;
                            hl.e3(gf1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            fc2Var.v3(null);
                        } else {
                            fc2Var.v3(this.x0);
                        }
                        fc2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    fl1Var.setMessageObject(fl1Var.getMessageObject());
                    fl1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        lq7.e().b(this, lq7.l4);
        lq7.f(this.currentAccount).b(this, lq7.h2);
        lq7.f(this.currentAccount).b(this, lq7.g2);
        lq7.f(this.currentAccount).b(this, lq7.f2);
        lq7.f(this.currentAccount).b(this, lq7.e2);
        lq7.e().b(this, lq7.C4);
        W0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ef7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = lq7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new cf1(this, b)), this.classGuid);
        setBulletinDelegate(new oy(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.e().n(this, lq7.l4);
        lq7.f(this.currentAccount).n(this, lq7.h2);
        lq7.f(this.currentAccount).n(this, lq7.g2);
        lq7.f(this.currentAccount).n(this, lq7.f2);
        lq7.f(this.currentAccount).n(this, lq7.e2);
        lq7.e().n(this, lq7.C4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            c0d c0dVar = wf1Var.w;
            if (c0dVar != null) {
                c0dVar.b(false);
            }
            wf1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        zi4 zi4Var = zi4.f;
        if (zi4Var == null || !zi4Var.a) {
            return;
        }
        zi4 t = zi4.t();
        if (t.a) {
            tb0 tb0Var = (tb0) t.d;
            int i = dc0.G;
            tb0Var.b(false);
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
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            c0d c0dVar = wf1Var.w;
            if (c0dVar != null) {
                c0dVar.b(true);
            }
            wf1Var.G = false;
        }
        this.k0 = false;
        K0(false);
        if (this.l0) {
            this.l0 = false;
            vf1 vf1Var = this.F;
            if (vf1Var != null) {
                vf1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xrb.w0(null, xrb.Zc, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
