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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yf1 extends e implements ap7 {
    public static int R0 = 10;
    public static final int[] S0 = {ep7.T, ep7.r, ep7.s, ep7.C, ep7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final mf1 D0;
    public lx6 E;
    public pf1 E0;
    public vf1 F;
    public final ArrayList F0;
    public TextView G;
    public final ej6 G0;
    public iv1 H;
    public kf1 H0;
    public FrameLayout I;
    public int I0;
    public l82 J;
    public gf1 J0;
    public LinearLayout K;
    public ec2 K0;
    public ImageView L;
    public int L0;
    public wb M;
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
    public y57 Z;
    public final p05 a;
    public TLRPC.ChannelParticipant a0;
    public final ll0 b;
    public FrameLayout b0;
    public final ll0 c;
    public ImageView c0;
    public final dr3 d;
    public qoa d0;
    public final int e;
    public yc e0;
    public final TLRPC.Chat f;
    public ix f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final ej6 m0;
    public FrameLayout n;
    public final ej6 n0;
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
    public ej6 y0;
    public final on z0;

    public yf1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new ej6();
        this.n0 = new ej6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new on(S0);
        this.A0 = new HashMap();
        this.D0 = new mf1(this);
        this.F0 = new ArrayList();
        this.G0 = new ej6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new xf1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        sz4 sz4Var = this.glassEngine;
        sz4Var.a = new df1(this);
        sz4Var.d = new d05(gl.M(48.0f));
        p05 p05Var = new p05();
        this.a = p05Var;
        ll0 ll0Var = new ll0(p05Var, p05Var, p05Var);
        this.b = ll0Var;
        ll0Var.j = this.glassEngine;
        if (Build.VERSION.SDK_INT < 31 || !kha.f()) {
            this.d = null;
            this.e = 0;
            ll0 ll0Var2 = new ll0(p05Var, p05Var, p05Var);
            this.c = ll0Var2;
            ll0Var2.j = this.glassEngine;
        } else {
            dr3 dr3Var = new dr3(false);
            this.d = dr3Var;
            this.glassEngine.a(dr3Var);
            o05 o05Var = new o05(p05Var);
            o05Var.d = dr3Var;
            o05Var.e = -3;
            o05Var.f = p05Var;
            if (l96.e(262144)) {
                o05 o05Var2 = new o05(p05Var);
                o05Var2.d = dr3Var;
                o05Var2.e = -2;
                o05Var2.f = p05Var;
                ll0 ll0Var3 = new ll0(o05Var2, o05Var2, o05Var2);
                this.c = ll0Var3;
                ll0Var3.j = this.glassEngine;
                int M = l96.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
                ll0Var3.d = M;
                ll0Var3.e = M;
                ll0Var3.k = true;
                this.e = 0;
            } else {
                ll0 ll0Var4 = new ll0(o05Var, o05Var, o05Var);
                this.c = ll0Var4;
                ll0Var4.j = this.glassEngine;
                int M2 = l96.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
                ll0Var4.d = M2;
                ll0Var4.e = M2;
                this.e = gl.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static mu8 O0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (fn2 fn2Var : (fn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
            if (fn2Var != null) {
                Drawable drawable = fn2Var.c;
                if (drawable instanceof mu8) {
                    return (mu8) drawable;
                }
            }
        }
        return null;
    }

    public static void c1(int i, y57 y57Var) {
        if (y57Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = y57Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = y57Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            y57Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = sc6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        y57Var.h5();
    }

    public static CharSequence e1(SpannableStringBuilder spannableStringBuilder) {
        int t = gl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            xk1.j();
            spannableStringBuilder.setSpan(xk1.g(gl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final y57 H0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        y57 y57Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                y57Var = null;
                break;
            }
            y57Var = (y57) arrayList2.get(i);
            if (y57Var != null && y57Var.U == 1 && y57Var.J0 == j) {
                break;
            }
            i++;
        }
        if (y57Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((y57) arrayList.get(0)).k.date;
            } catch (Exception e) {
                yc4.g(e, true);
            }
            y57Var = new y57(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        y57Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            y57Var.J0 = -1L;
        } else {
            y57Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y57.D5(sc6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new xz(b2)).distinct().map(new ef1(this, b)).filter(new dh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            mu8 O0 = O0(y57Var.v);
            if (O0 == null) {
                O0 = new mu8(sc6.M0(z ? 2131750993 : 2131750992, null));
                Typeface o = gl.o();
                gn gnVar = O0.a;
                gnVar.x(o);
                gnVar.w(gl.M(10.0f));
                if (O0.c != -1) {
                    O0.c = -1;
                    O0.invalidateSelf();
                }
                O0.a(503316480);
            } else {
                O0.a.t(sc6.M0(z ? 2131750993 : 2131750992, null), false, true);
            }
            O0.setBounds(0, 0, O0.getIntrinsicWidth(), gl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new fn2(0, O0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        y57Var.v = spannableStringBuilder;
        y57 y57Var2 = arrayList.size() > 0 ? (y57) b00.g(1, arrayList) : null;
        if (y57Var2 != null) {
            long j3 = y57Var2.T;
            ej6 ej6Var = this.G0;
            if (!ej6Var.d(j3)) {
                long j4 = y57Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                ej6Var.k(j4, Integer.valueOf(i2));
            }
            y57Var.m1 = ((Integer) ej6Var.f(y57Var2.T)).intValue();
        }
        return y57Var;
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
        if (!chat.megagroup || this.v0 == null || !fd2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (y57.B1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void J0(y57 y57Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        if (y57Var.D == 3) {
            hdVar.U = sc6.M0(2131747901, null);
        } else {
            hdVar.U = sc6.a0(null, null, 2131747928, y57Var.F0().mime_type);
        }
        showDialog(hdVar);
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
    
        if (ot6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (ot6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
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
        y57 messageObject = view instanceof ec2 ? ((ec2) view).getMessageObject() : view instanceof fl1 ? ((fl1) view).getMessageObject() : null;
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
                if (y57.Q4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.s4() || messageObject.J2()) {
                    num = 5;
                    TLRPC.InputStickerSet j1 = y57.j1(messageObject.k);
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.I3() || y57.K4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            tc4 fileLoader = yf1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (tc4.N(message2, false, true).exists()) {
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
            y57 y57Var = messageObject;
            TLRPC.Chat chat = yf1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        bu5 bu5Var = new bu5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, fd2.V(chat));
                        bu5Var.e2 = false;
                        bu5Var.show();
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
                        mutate.setColorFilter(new PorterDuffColorFilter(yf1Var.getThemedColor(pqb.xj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, gl.M(10.0f), gl.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131750952, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) sc6.M0(2131752484, null));
                        spannableStringBuilder.setSpan(new b31(yf1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        w21 I = e31.b0(yf1Var).I(R.raw.msg_antispam, sc6.M0(2131752427, null), gl.H2(sc6.M0(2131752428, null), spannableStringBuilder, "%s"));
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
            y57 y57Var2 = yf1Var.Z;
            if (y57Var2.D == 0 || y57Var2.z != null) {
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
                            showDialog(new i7b(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        le5 le5Var = new le5(chat.id, 0);
                        TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            le5Var.h0(N0);
                            yf1Var.presentFragment(le5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && fd2.y(13, chat)) {
                        hj2 hj2Var = new hj2(yf1Var.getParentActivity(), chat);
                        hj2Var.v1 = new if1(yf1Var);
                        yf1Var.showDialog(hj2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = yf1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && y57.M3(messageMedia.webpage.document)) {
                    b00.t(null, 2131745650, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    b00.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(sc6.M0(2131745651, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(sc6.M0(2131745179, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        b00.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(sc6.M0(2131745651, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(sc6.M0(2131745179, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        b00.t(null, 2131745649, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(sc6.M0(2131745651, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(sc6.M0(2131745179, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = yf1Var.Z.k;
                        if (y57.n1(message3) == null || !y57.E3(y57.n1(message3).document)) {
                            arrayList.add(sc6.M0(2131754362, null));
                        } else {
                            arrayList.add(sc6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = yf1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? ce7.s1(yf1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != pdc.h(yf1Var.currentAccount).e() && uv2.r(yf1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            b00.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(yf1Var.Z.k.media.phone_number)) {
                            b00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(sc6.M0(2131752607, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (y57.K4(yf1Var.Z.k)) {
                b00.t(null, 2131745649, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(sc6.M0(2131745179, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (yf1Var.Z.I3()) {
                    b00.t(null, 2131745631, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(sc6.M0(2131745179, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (yf1Var.Z.F0() != null) {
                        if (y57.M3(yf1Var.Z.F0())) {
                            str2 = null;
                            b00.t(null, 2131745650, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        b00.t(str2, 2131745651, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(sc6.M0(2131745179, str2));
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
            if (fd2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = y57Var.k) != null && message.from_id != null && (X1 = yf1Var.getMessagesController().X1(Long.valueOf(yf1Var.Z.k.from_id.user_id))) != null && !cec.D(X1)) {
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
            yc ycVar = new yc((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = ycVar;
            ycVar.setOutlineProvider(new xi((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ix ixVar = new ix(getParentActivity());
            this.f0 = ixVar;
            ixVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, que.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, que.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            wf1 wf1Var = this.Y;
            yc ycVar2 = this.e0;
            int i = gl.u;
            wf1Var.addView(ycVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            y57 y57Var = (y57) arrayList4.get(i);
            long j = (y57Var == null || (tL_channelAdminLogEvent2 = y57Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (y57Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                y57Var.m1 = i2;
            }
            int i3 = i + 1;
            y57 y57Var2 = i3 < arrayList4.size() ? (y57) arrayList4.get(i3) : null;
            long j2 = (y57Var2 == null || (tL_channelAdminLogEvent = y57Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(y57Var);
            } else {
                arrayList2.add(y57Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = y57Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((y57) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((y57) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    y57 y57Var3 = (y57) b00.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(y57Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            c1(0, (y57) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        c1(arrayList3.size() - 1, y57Var3);
                        arrayList2.add(y57Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = y57Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        y57Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = y57Var.T;
                    y57 H0 = H0(j3, y57Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(H0);
                }
                if (!arrayList6.isEmpty()) {
                    y57 y57Var4 = (y57) b00.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(H0(y57Var4.T, y57Var4.L1.user_id, arrayList6, true, false));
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
        dr3 dr3Var;
        if (Build.VERSION.SDK_INT < 31 || (dr3Var = this.d) == null) {
            return;
        }
        if (svd.a(i, 4)) {
            c05 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            dr3Var.h(e);
        }
        wf1 wf1Var = this.Y;
        Objects.requireNonNull(wf1Var);
        dr3Var.e(new mr0(wf1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, y57] */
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
        y57 y57Var = this.Z;
        if (y57Var != null) {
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
                    String str = y57Var.k.attachPath;
                    if (str != null && str.length() > 0 && !dp1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        tc4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = tc4.N(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || g11.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.h0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = y57Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        tc4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File N = tc4.N(message2, false, true);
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
                                    v89 v89Var = (v89) this.w.L(K0);
                                    if (v89Var != null) {
                                        this.j0 = v89Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            oqb u = pqb.u(file, this.Z.I0(), null, true);
                            if (u != null) {
                                presentFragment(new ftb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = sc6.M0(R.string.AppName, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M02;
                                hdVar.U = sc6.M0(2131748946, null);
                                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                showDialog(hdVar);
                            }
                        } else if (sc6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = sc6.M0(R.string.AppName, null);
                            hd hdVar2 = alertDialog$Builder2.a;
                            hdVar2.S = M03;
                            hdVar2.U = sc6.M0(2131748947, null);
                            alertDialog$Builder2.j(sc6.M0(2131747550, null), null);
                            showDialog(hdVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = y57Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !dp1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        tc4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = tc4.N(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131745179, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new i7b(getParentActivity(), this, y57.j1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !g11.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = tc4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.S0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !dp1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    tc4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = tc4.N(message4, false, true).toString();
                                }
                                MediaController.h0(str5, getParentActivity(), this.Z.I3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            ce7.s1(this.currentAccount).E4(this.Z, y57Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new lu2(bundle));
                                    break;
                                case 16:
                                    gl.g(y57Var.k.media.phone_number);
                                    e31.b0(this).i(sc6.M0(2131747014, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(fg3.n(this.a0.peer)));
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
                    String str6 = y57Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !dp1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        tc4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = tc4.N(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || g11.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.h0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long Z0 = y57Var.Z0();
                if (0 != Z0) {
                    if (Z0 > 0) {
                        TLRPC.User X13 = ce7.s1(this.currentAccount).X1(Long.valueOf(Z0));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) uv2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (Z0 < 0 && (M0 = ce7.s1(this.currentAccount).M0(Long.valueOf(-Z0))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(y57Var.v)) {
                    spannableStringBuilder.append((CharSequence) y57Var.k.message);
                } else {
                    spannableStringBuilder.append(y57Var.v);
                }
                gl.g(spannableStringBuilder);
                e31.b0(this).i(sc6.M0(2131748335, null)).j();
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(gl.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        nrb.h(pqb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), que.o(-1, 8));
            } else {
                a8 a8Var = new a8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                a8Var.setMinimumWidth(gl.M(200.0f));
                a8Var.j((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    a8Var.d(getThemedColor(pqb.q7), getThemedColor(pqb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8Var.setOnClickListener(new hf((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        jf1 jf1Var = new jf1(this, this.Y.getContext(), (byte) 0);
        jf1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, que.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        jf1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        kf1 kf1Var = new kf1(this, jf1Var);
        this.H0 = kf1Var;
        kf1Var.e = true;
        kf1Var.c = (short) 220;
        kf1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        jf1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - jf1Var.getMeasuredWidth()) + rect.left) - gl.M(28.0f);
        if (left < gl.M(6.0f)) {
            left = gl.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - gl.M(6.0f)) - jf1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - gl.M(6.0f)) - jf1Var.getMeasuredWidth();
        }
        if (gl.P1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = gl.M(48.0f) + jf1Var.getMeasuredHeight();
        int Q = this.Y.Q();
        if (Q > gl.M(20.0f)) {
            height += Q;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > gl.M(240.0f)) {
                i += gl.M(240.0f) - M;
            }
            if (i < this.w.getY() + gl.M(24.0f)) {
                i = (int) (this.w.getY() + gl.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - gl.M(8.0f)) {
                    i = i3 - gl.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : gl.m;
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
            if (dialog instanceof ib) {
                ((ib) dialog).a1(this.v0);
            }
        }
    }

    public final void U0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        y57 y57Var;
        int i = 0;
        this.E0.N = false;
        Z0(false);
        ce7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ce7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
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
            ej6 ej6Var = this.m0;
            if (ej6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                y57 y57Var2 = new y57(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (y57Var2.U >= 0) {
                    ej6Var.k(tL_channelAdminLogEvent.id, y57Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            y57 y57Var3 = (y57) arrayList.get(size);
            if (y57Var3 != null && y57Var3.U != 0 && y57Var3.L1() >= 0) {
                this.n0.k(y57Var3.L1(), y57Var3);
            }
            if (y57Var3 != null && (message = y57Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            y57Var = null;
                            break;
                        }
                        if (size != i3) {
                            y57Var = (y57) arrayList.get(i3);
                            if (y57Var.U != 1 && y57Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (y57Var != null) {
                        y57Var3.C = y57Var;
                    }
                }
                arrayList2.add(y57Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            ot6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new gf1(this, b), getClassGuid(), null);
        }
        N0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        gl.U3(this.n, false, 0.3f, true, true);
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
        ce7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ce7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            ej6 ej6Var = this.m0;
            if (ej6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                y57 y57Var = new y57(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (y57Var.U >= 0 && (((tL_channelAdminLogEvent = y57Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !ej6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, y57Var);
                    ej6Var.k(tL_channelAdminLogEvent2.id, y57Var);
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
                gl.U3(frameLayout, true, 0.3f, true, true);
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
        tL_channels_getAdminLog.channel = ce7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ce7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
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
        tL_channels_getAdminLog.channel = ce7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ce7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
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
            this.N0 = view instanceof ec2 ? ((ec2) view).getMessageObject().T : view instanceof fl1 ? ((fl1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    public final int a1(y57 y57Var) {
        ec2 ec2Var = this.K0;
        if (ec2Var != null) {
            ec2Var.ud = 0;
            ec2Var.vd = null;
        }
        return 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.wf));
        hashSet.add(Integer.valueOf(pqb.vf));
        hashSet.add(Integer.valueOf(pqb.Gc));
        hashSet.add(Integer.valueOf(pqb.hf));
        hashSet.add(Integer.valueOf(pqb.Ic));
        hashSet.add(Integer.valueOf(pqb.Hc));
        hashSet.add(Integer.valueOf(pqb.kf));
        hashSet.add(Integer.valueOf(pqb.jf));
        hashSet.add(Integer.valueOf(pqb.md));
        hashSet.add(Integer.valueOf(pqb.af));
        hashSet.add(Integer.valueOf(pqb.ld));
        hashSet.add(Integer.valueOf(pqb.Ze));
        hashSet.add(Integer.valueOf(pqb.Hb));
        hashSet.add(Integer.valueOf(pqb.Fc));
        hashSet.add(Integer.valueOf(pqb.Gb));
        hashSet.add(Integer.valueOf(pqb.Ec));
        hashSet.add(Integer.valueOf(pqb.Rb));
        hashSet.add(Integer.valueOf(pqb.Ld));
        hashSet.add(Integer.valueOf(pqb.Be));
        hashSet.add(Integer.valueOf(pqb.Cc));
        hashSet.add(Integer.valueOf(pqb.Ae));
        hashSet.add(Integer.valueOf(pqb.Bc));
        hashSet.add(Integer.valueOf(pqb.ze));
        hashSet.add(Integer.valueOf(pqb.Ac));
        hashSet.add(Integer.valueOf(pqb.ye));
        hashSet.add(Integer.valueOf(pqb.zc));
        hashSet.add(Integer.valueOf(pqb.xe));
        hashSet.add(Integer.valueOf(pqb.yc));
        hashSet.add(Integer.valueOf(pqb.we));
        hashSet.add(Integer.valueOf(pqb.xc));
        hashSet.add(Integer.valueOf(pqb.ve));
        hashSet.add(Integer.valueOf(pqb.wc));
        hashSet.add(Integer.valueOf(pqb.ue));
        hashSet.add(Integer.valueOf(pqb.vc));
        hashSet.add(Integer.valueOf(pqb.te));
        hashSet.add(Integer.valueOf(pqb.uc));
        hashSet.add(Integer.valueOf(pqb.se));
        hashSet.add(Integer.valueOf(pqb.tc));
        hashSet.add(Integer.valueOf(pqb.re));
        hashSet.add(Integer.valueOf(pqb.sc));
        hashSet.add(Integer.valueOf(pqb.qe));
        hashSet.add(Integer.valueOf(pqb.rc));
        hashSet.add(Integer.valueOf(pqb.pe));
        hashSet.add(Integer.valueOf(pqb.qc));
        hashSet.add(Integer.valueOf(pqb.me));
        hashSet.add(Integer.valueOf(pqb.oe));
        hashSet.add(Integer.valueOf(pqb.ne));
        hashSet.add(Integer.valueOf(pqb.le));
        hashSet.add(Integer.valueOf(pqb.mc));
        hashSet.add(Integer.valueOf(pqb.ke));
        hashSet.add(Integer.valueOf(pqb.lc));
        hashSet.add(Integer.valueOf(pqb.je));
        hashSet.add(Integer.valueOf(pqb.kc));
        hashSet.add(Integer.valueOf(pqb.ie));
        hashSet.add(Integer.valueOf(pqb.cc));
        hashSet.add(Integer.valueOf(pqb.ge));
        hashSet.add(Integer.valueOf(pqb.ec));
        hashSet.add(Integer.valueOf(pqb.fe));
        hashSet.add(Integer.valueOf(pqb.jc));
        hashSet.add(Integer.valueOf(pqb.ee));
        hashSet.add(Integer.valueOf(pqb.be));
        hashSet.add(Integer.valueOf(pqb.ic));
        hashSet.add(Integer.valueOf(pqb.ae));
        hashSet.add(Integer.valueOf(pqb.hc));
        hashSet.add(Integer.valueOf(pqb.Zd));
        hashSet.add(Integer.valueOf(pqb.Yd));
        hashSet.add(Integer.valueOf(pqb.Yb));
        hashSet.add(Integer.valueOf(pqb.Ud));
        hashSet.add(Integer.valueOf(pqb.Xb));
        hashSet.add(Integer.valueOf(pqb.Td));
        hashSet.add(Integer.valueOf(pqb.Sd));
        hashSet.add(Integer.valueOf(pqb.Wb));
        hashSet.add(Integer.valueOf(pqb.Rd));
        hashSet.add(Integer.valueOf(pqb.Vb));
        hashSet.add(Integer.valueOf(pqb.Qd));
        hashSet.add(Integer.valueOf(pqb.Ub));
        hashSet.add(Integer.valueOf(pqb.Pd));
        hashSet.add(Integer.valueOf(pqb.Od));
        hashSet.add(Integer.valueOf(pqb.Md));
        hashSet.add(Integer.valueOf(pqb.Id));
        hashSet.add(Integer.valueOf(pqb.Qb));
        hashSet.add(Integer.valueOf(pqb.Hd));
        hashSet.add(Integer.valueOf(pqb.Pb));
        hashSet.add(Integer.valueOf(pqb.Fd));
        hashSet.add(Integer.valueOf(pqb.Ed));
        hashSet.add(Integer.valueOf(pqb.Dd));
        hashSet.add(Integer.valueOf(pqb.Cd));
        hashSet.add(Integer.valueOf(pqb.Ob));
        hashSet.add(Integer.valueOf(pqb.Bd));
        hashSet.add(Integer.valueOf(pqb.Ad));
        hashSet.add(Integer.valueOf(pqb.zd));
        hashSet.add(Integer.valueOf(pqb.xd));
        hashSet.add(Integer.valueOf(pqb.wd));
        hashSet.add(Integer.valueOf(pqb.qa));
        hashSet.add(Integer.valueOf(pqb.r7));
        hashSet.add(Integer.valueOf(pqb.zb));
        hashSet.add(Integer.valueOf(pqb.vd));
        hashSet.add(Integer.valueOf(pqb.ud));
        hashSet.add(Integer.valueOf(pqb.Nb));
        hashSet.add(Integer.valueOf(pqb.Mb));
        hashSet.add(Integer.valueOf(pqb.td));
        hashSet.add(Integer.valueOf(pqb.sd));
        hashSet.add(Integer.valueOf(pqb.rd));
        hashSet.add(Integer.valueOf(pqb.Lb));
        hashSet.add(Integer.valueOf(pqb.Kb));
        hashSet.add(Integer.valueOf(pqb.qd));
        hashSet.add(Integer.valueOf(pqb.pd));
        hashSet.add(Integer.valueOf(pqb.od));
        hashSet.add(Integer.valueOf(pqb.Jb));
        hashSet.add(Integer.valueOf(pqb.Ib));
        hashSet.add(Integer.valueOf(pqb.jd));
        hashSet.add(Integer.valueOf(pqb.Db));
        hashSet.add(Integer.valueOf(pqb.Cb));
        hashSet.add(Integer.valueOf(pqb.Bb));
        hashSet.add(Integer.valueOf(pqb.Ab));
        hashSet.add(Integer.valueOf(pqb.Yc));
        hashSet.add(Integer.valueOf(pqb.Xc));
        hashSet.add(Integer.valueOf(pqb.Wc));
        hashSet.add(Integer.valueOf(pqb.Vc));
        hashSet.add(Integer.valueOf(pqb.dd));
        hashSet.add(Integer.valueOf(pqb.cd));
        hashSet.add(Integer.valueOf(pqb.bd));
        hashSet.add(Integer.valueOf(pqb.ad));
        hashSet.add(Integer.valueOf(pqb.sb));
        hashSet.add(Integer.valueOf(pqb.wb));
        hashSet.add(Integer.valueOf(pqb.vb));
        hashSet.add(Integer.valueOf(pqb.ub));
        hashSet.add(Integer.valueOf(pqb.rb));
        hashSet.add(Integer.valueOf(pqb.tb));
        hashSet.add(Integer.valueOf(pqb.ta));
        hashSet.add(Integer.valueOf(pqb.Uc));
        hashSet.add(Integer.valueOf(pqb.ra));
        hashSet.add(Integer.valueOf(pqb.o8));
        hashSet.add(Integer.valueOf(pqb.n8));
        hashSet.add(Integer.valueOf(pqb.m8));
        hashSet.add(Integer.valueOf(pqb.l8));
        hashSet.add(Integer.valueOf(pqb.k8));
        hashSet.add(Integer.valueOf(pqb.j8));
        hashSet.add(Integer.valueOf(pqb.i8));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.B8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[LOOP:1: B:31:0x0096->B:42:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(y57 y57Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        y57 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                vf1 vf1Var = this.F;
                int i3 = vf1Var.f;
                if (K0 >= i3 && K0 < vf1Var.h) {
                    y57 y57Var2 = (y57) arrayList.get(K0 - i3);
                    if (y57Var2.U != 1 && y57Var2.L1() != 0 && !y57Var2.q4()) {
                        i2 = K0 - this.F.f;
                        i = (y57Var2.L1() < y57Var.L1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(y57Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            gf1 gf1Var = this.J0;
                            if (gf1Var != null) {
                                gl.r(gf1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = y57Var.L1();
                            int indexOf2 = arrayList.indexOf(y57Var) + this.F.f;
                            h1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof ec2) {
                                    y57 messageObject2 = ((ec2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.L1() == y57Var.L1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        a1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-gl.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof fl1) && (messageObject = ((fl1) childAt).getMessageObject()) != null && messageObject.L1() == y57Var.L1()) {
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
                                ec2 ec2Var = this.K0;
                                if (ec2Var == null) {
                                    ec2Var = new ec2(getParentActivity(), this.currentAccount);
                                    this.K0 = ec2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                ec2Var.f6 = chat != null;
                                ec2Var.k6 = fd2.T(chat) && chat.megagroup;
                                q0 = this.K0.q0(y57Var, null, false);
                            }
                            int max = Math.max(-gl.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            a1(y57Var);
                            xf1 xf1Var = this.M0;
                            xf1Var.a = y57Var;
                            xf1Var.e = max;
                            lx6 lx6Var = this.E;
                            lx6Var.b = i;
                            xf1Var.b = indexOf2;
                            xf1Var.d = max;
                            xf1Var.c = false;
                            lx6Var.k(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(y57Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new ec2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        pqb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!gl.P1());
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        l82 l82Var = new l82(context, null, false, null);
        this.J = l82Var;
        ps1 ps1Var = l82Var.h;
        if (ps1Var != null) {
            ps1Var.setTextSizePx(gl.M(17.5f));
        }
        ps1 ps1Var2 = l82Var.r;
        if (ps1Var2 != null) {
            ps1Var2.setTextSizePx(gl.M(13.5f));
        }
        l82Var.m0 = true;
        this.J.setOccupyStatusBar(!gl.P1());
        this.actionBar.addView(this.J, 0, que.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.u().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, b2);
        this.O = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        l82 l82Var2 = this.J;
        TLRPC.Chat chat = this.f;
        l82Var2.setTitle(chat.title);
        this.J.setSubtitle(sc6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        of1 of1Var = new of1(this, context);
        this.fragmentView = of1Var;
        this.Y = of1Var;
        of1Var.setOccupyStatusBar(!gl.P1());
        this.Y.U(pqb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        ql0 o = awd.o(this.resourceProvider);
        ll0 ll0Var = this.c;
        aVar.P(ll0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, que.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new uw9(this.M, this.Y, gl.M(12.0f), pqb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, que.t(54, 54, 17, 16, 20, 16, -4));
        wb wbVar = new wb(context, (byte) 14);
        this.M = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        wb wbVar2 = this.M;
        int i2 = pqb.Zc;
        nrb.X(wbVar2, i2, null);
        this.M.setPadding(gl.M(8.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        this.K.addView(this.M, que.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, que.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        fu fuVar = new fu((byte) 5, context, (Object) this);
        this.w = fuVar;
        fuVar.setOnItemClickListener(new wj6(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        fu fuVar2 = this.w;
        vf1 vf1Var = new vf1(this, context);
        this.F = vf1Var;
        fuVar2.setAdapter(vf1Var);
        this.w.setClipToPadding(false);
        fu fuVar3 = this.w;
        int i3 = gl.m;
        int i4 = this.e;
        fuVar3.setPadding(0, gl.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, gl.M(60.0f) + i4 + gl.n);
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
        lx6 lx6Var = new lx6(this.w, this.y);
        this.E = lx6Var;
        lx6Var.n = new df1(this);
        lx6Var.r = this.M0;
        this.Y.addView(this.w, que.c(-1.0f, -1));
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
        this.X.setFadeZoneTop(gl.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m);
        this.X.setFadeHeightTop(gl.M(60.0f));
        this.X.setFadeZoneBottom(gl.M(7.0f) + gl.M(44.0f) + gl.M(9.0f) + gl.n);
        this.X.setFadeHeightBottom(gl.M(60.0f));
        this.Y.addView(this.X, que.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, que.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new uw9(this.r, this.Y, gl.M(18.0f), pqb.f2));
        this.n.addView(this.r, que.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        this.s.setProgressColor(pqb.w0(null, i2, false));
        this.n.addView(this.s, que.e(32, 32, 17));
        fl1 fl1Var = new fl1(context);
        this.N = fl1Var;
        fl1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, que.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        kqb kqbVar = this.resourceProvider;
        iv1 iv1Var = new iv1(context, kqbVar, awd.b(kqbVar), ll0Var);
        this.H = iv1Var;
        iv1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-gl.n);
        this.H.c(4, true, false);
        iv1 iv1Var2 = this.H;
        jl0 c = iv1Var2.n.c(iv1Var2, null, false);
        c.q(iv1Var2.r);
        km8.r(c, gl.M(22.0f), 6.0f);
        iv1Var2.w = c;
        this.Y.addView(this.H, que.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: hf1
            public final /* synthetic */ yf1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                yf1 yf1Var = this.b;
                switch (b4) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            ib ibVar = new ib(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            ibVar.a1(yf1Var.v0);
                            ibVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(ibVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(sc6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(sc6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.S = sc6.M0(2131750932, null);
                        yf1Var.showDialog(hdVar);
                        break;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            gl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) ij.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(gl.o());
        nrb.X(this.G, pqb.sf, null);
        this.G.setText(sc6.M0(2131745703, null));
        this.G.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, que.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: hf1
            public final /* synthetic */ yf1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                yf1 yf1Var = this.b;
                switch (b4) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            ib ibVar = new ib(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            ibVar.a1(yf1Var.v0);
                            ibVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(ibVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(sc6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(sc6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.S = sc6.M0(2131750932, null);
                        yf1Var.showDialog(hdVar);
                        break;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            gl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) ij.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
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
        this.b0.setPadding(0, gl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, que.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        nrb.s(this.c0, pqb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, que.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: hf1
            public final /* synthetic */ yf1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                yf1 yf1Var = this.b;
                switch (b4) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            ib ibVar = new ib(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            ibVar.a1(yf1Var.v0);
                            ibVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(ibVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(sc6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(sc6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.S = sc6.M0(2131750932, null);
                        yf1Var.showDialog(hdVar);
                        break;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            gl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) ij.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        qoa qoaVar = new qoa(context);
        this.d0 = qoaVar;
        nrb.W(qoaVar, pqb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(gl.o());
        this.b0.addView(this.d0, que.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            gl.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            gl.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        fu fuVar5 = this.w;
        fuVar5.X1 = true;
        fuVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(gl.M(51.0f));
        this.Y.addView(this.x, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        f1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ce7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        bu5 bu5Var = new bu5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, fd2.T(chat));
        bu5Var.d2 = new nf1(this);
        bu5Var.show();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ec2 ec2Var;
        y57 messageObject;
        ec2 ec2Var2;
        y57 messageObject2;
        ec2 ec2Var3;
        y57 messageObject3;
        boolean z;
        if (i == ep7.l4) {
            fu fuVar = this.w;
            if (fuVar != null) {
                fuVar.k1();
                return;
            }
            return;
        }
        if (i != ep7.h2) {
            if (i == ep7.f2 || i == ep7.g2) {
                fu fuVar2 = this.w;
                if (fuVar2 != null) {
                    int childCount = fuVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof ec2) && (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) != null) {
                            if (y57.Q4(messageObject.k) || messageObject.I3()) {
                                ec2Var.R3(false, true, false);
                            } else if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                ec2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != ep7.e2) {
                if (i != ep7.C4 || this.fragmentView == null) {
                    return;
                }
                this.Y.U(pqb.r0());
                this.r.invalidate();
                wb wbVar = this.M;
                if (wbVar != null) {
                    wbVar.invalidate();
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
                    if ((childAt2 instanceof ec2) && (messageObject2 = (ec2Var2 = (ec2) childAt2).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                        y57 y57Var = MediaController.z().v0;
                        if (y57Var != null) {
                            messageObject2.b0 = y57Var.b0;
                            messageObject2.i0 = y57Var.i0;
                            messageObject2.j0 = y57Var.j0;
                            ec2Var2.W3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((y57) objArr[0]).g4()) {
            MediaController.z().t0(M0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof ec2) {
                    ec2 ec2Var4 = (ec2) childAt3;
                    y57 messageObject4 = ec2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                        ImageReceiver photoImage = ec2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(ec2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                y57 y57Var2 = MediaController.z().v0;
                if (z) {
                    MediaController.z().n0(true);
                } else {
                    this.e0.setTranslationY((-gl.u) - 100);
                    this.fragmentView.invalidate();
                    if (y57Var2 != null && y57Var2.g4() && (this.W || MediaController.z().I0 != null)) {
                        MediaController.z().n0(false);
                    }
                }
            }
        }
        fu fuVar4 = this.w;
        if (fuVar4 != null) {
            int childCount4 = fuVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof ec2) && (messageObject3 = (ec2Var3 = (ec2) childAt4).getMessageObject()) != null) {
                    if (y57.Q4(messageObject3.k) || messageObject3.I3()) {
                        ec2Var3.R3(false, true, false);
                    } else if (messageObject3.g4()) {
                        ec2Var3.o0(null, false);
                        if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.F5();
                            ec2Var3.invalidate();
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
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(sc6.M0(2131747924, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(sc6.M0(2131747923, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        boolean z = this.f.megagroup;
        wb wbVar = this.M;
        if (z) {
            SpannableStringBuilder T2 = gl.T2(sc6.M0(2131750969, null));
            e1(T2);
            wbVar.setText(T2);
        } else {
            SpannableStringBuilder T22 = gl.T2(sc6.M0(2131750968, null));
            e1(T22);
            wbVar.setText(T22);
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
            if (childAt instanceof mc2) {
                mc2 mc2Var = (mc2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                mc2Var.f = y;
                mc2Var.h = backgroundSizeY;
            } else if (childAt instanceof ec2) {
                ec2 ec2Var = (ec2) childAt;
                int top = ec2Var.getTop();
                ec2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = ec2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                ec2Var.D3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - gl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                y57 messageObject = ec2Var.getMessageObject();
                if (this.e0 != null && messageObject.g4() && MediaController.z().H(messageObject)) {
                    ImageReceiver photoImage = ec2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof fl1) {
                fl1 fl1Var = (fl1) childAt;
                fl1Var.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (fl1Var.S()) {
                    fl1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof ec2) || (childAt instanceof fl1)) {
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
        yc ycVar = this.e0;
        if (ycVar != null) {
            if (z2) {
                MediaController.z().n0(true);
            } else {
                ycVar.setTranslationY((-gl.u) - 100);
                this.fragmentView.invalidate();
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.g4() && this.W) {
                    MediaController.z().n0(false);
                }
            }
        }
        if (view != null) {
            this.N.h0((view instanceof ec2 ? ((ec2) view).getMessageObject() : ((fl1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof ec2) && !(view3 instanceof fl1)) {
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
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ee));
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        arrayList.add(new prb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.A8));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Sb));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nd));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Tb));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vd));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zb));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wd));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.ac));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.nc));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.pc));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.oc));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.gf));
        arrayList.add(new prb(this.w, 131072, new Class[]{kf2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (orb) null, pqb.xf));
        View view = this.r;
        int i = pqb.cd;
        arrayList.add(new prb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        return arrayList;
    }

    public final void h1() {
        fu fuVar = this.w;
        if (fuVar != null) {
            int childCount = fuVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    y57 messageObject = ec2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.z()) {
                            ec2Var.setDrawSelectionBackground(false);
                            ec2Var.m3(false, true);
                            ec2Var.o3(false, false, true);
                        }
                        ec2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            gf1 gf1Var = this.J0;
                            if (gf1Var != null) {
                                gl.r(gf1Var);
                            }
                            gf1 gf1Var2 = new gf1(this, b);
                            this.J0 = gf1Var2;
                            gl.e3(gf1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            ec2Var.v3(null);
                        } else {
                            ec2Var.v3(this.x0);
                        }
                        ec2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        ep7.e().b(this, ep7.l4);
        ep7.f(this.currentAccount).b(this, ep7.h2);
        ep7.f(this.currentAccount).b(this, ep7.g2);
        ep7.f(this.currentAccount).b(this, ep7.f2);
        ep7.f(this.currentAccount).b(this, ep7.e2);
        ep7.e().b(this, ep7.C4);
        W0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ce7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = ep7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new cf1(this, b)), this.classGuid);
        setBulletinDelegate(new oy(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.e().n(this, ep7.l4);
        ep7.f(this.currentAccount).n(this, ep7.h2);
        ep7.f(this.currentAccount).n(this, ep7.g2);
        ep7.f(this.currentAccount).n(this, ep7.f2);
        ep7.f(this.currentAccount).n(this, ep7.e2);
        ep7.e().n(this, ep7.C4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            kyc kycVar = wf1Var.w;
            if (kycVar != null) {
                kycVar.b(false);
            }
            wf1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        si4 si4Var = si4.f;
        if (si4Var == null || !si4Var.a) {
            return;
        }
        si4 r = si4.r();
        if (r.a) {
            tb0 tb0Var = (tb0) r.d;
            int i = dc0.G;
            tb0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.z().t0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            kyc kycVar = wf1Var.w;
            if (kycVar != null) {
                kycVar.b(true);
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
                radialProgressView.setProgressColor(pqb.w0(null, pqb.Zc, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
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
