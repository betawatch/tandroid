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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xg1 extends e implements as7 {
    public static int R0 = 10;
    public static final int[] S0 = {es7.T, es7.r, es7.s, es7.C, es7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final lg1 D0;
    public e07 E;
    public og1 E0;
    public ug1 F;
    public final ArrayList F0;
    public TextView G;
    public final am6 G0;
    public hw1 H;
    public jg1 H0;
    public FrameLayout I;
    public int I0;
    public t92 J;
    public fg1 J0;
    public LinearLayout K;
    public ld2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final wg1 M0;
    public em1 N;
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
    public k02 X;
    public vg1 Y;
    public t87 Z;
    public final c35 a;
    public TLRPC.ChannelParticipant a0;
    public final im0 b;
    public FrameLayout b0;
    public final im0 c;
    public ImageView c0;
    public final us3 d;
    public ura d0;
    public final int e;
    public gd e0;
    public final TLRPC.Chat f;
    public ux f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final am6 m0;
    public FrameLayout n;
    public final am6 n0;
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
    public ru w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public ls y;
    public am6 y0;
    public final bo z0;

    public xg1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new am6();
        this.n0 = new am6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new bo(S0);
        this.A0 = new HashMap();
        this.D0 = new lg1(this);
        this.F0 = new ArrayList();
        this.G0 = new am6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new wg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        e25 e25Var = this.glassEngine;
        e25Var.a = new cg1(this);
        c35 c35Var = new c35();
        this.a = c35Var;
        im0 im0Var = new im0(c35Var, c35Var, c35Var);
        this.b = im0Var;
        im0Var.j = e25Var;
        if (Build.VERSION.SDK_INT < 31 || !mka.f()) {
            this.d = null;
            this.e = 0;
            im0 im0Var2 = new im0(c35Var, c35Var, c35Var);
            this.c = im0Var2;
            im0Var2.j = this.glassEngine;
        } else {
            us3 us3Var = new us3(false);
            this.d = us3Var;
            this.glassEngine.a(us3Var);
            b35 b35Var = new b35(c35Var);
            b35Var.d = us3Var;
            b35Var.e = -3;
            b35Var.f = c35Var;
            if (gc6.e(262144)) {
                b35 b35Var2 = new b35(c35Var);
                b35Var2.d = us3Var;
                b35Var2.e = -2;
                b35Var2.f = c35Var;
                im0 im0Var3 = new im0(b35Var2, b35Var2, b35Var2);
                this.c = im0Var3;
                im0Var3.j = this.glassEngine;
                int M = gc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
                im0Var3.d = M;
                im0Var3.e = M;
                im0Var3.k = true;
                this.e = 0;
            } else {
                im0 im0Var4 = new im0(b35Var, b35Var, b35Var);
                this.c = im0Var4;
                im0Var4.j = this.glassEngine;
                int M2 = gc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
                im0Var4.d = M2;
                im0Var4.e = M2;
                this.e = ol.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static qx8 P0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (mo2 mo2Var : (mo2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), mo2.class)) {
            if (mo2Var != null) {
                Drawable drawable = mo2Var.c;
                if (drawable instanceof qx8) {
                    return (qx8) drawable;
                }
            }
        }
        return null;
    }

    public static void d1(int i, t87 t87Var) {
        if (t87Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = t87Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = t87Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            t87Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = pf6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        t87Var.i5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = ol.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            wl1.j();
            spannableStringBuilder.setSpan(wl1.g(ol.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final t87 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        t87 t87Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                t87Var = null;
                break;
            }
            t87Var = (t87) arrayList2.get(i);
            if (t87Var != null && t87Var.U == 1 && t87Var.J0 == j) {
                break;
            }
            i++;
        }
        if (t87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((t87) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ve4.g(e, true);
            }
            t87Var = new t87(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        t87Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            t87Var.J0 = -1L;
        } else {
            t87Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t87.E5(pf6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new w00(b2)).distinct().map(new dg1(this, b)).filter(new lh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            qx8 P0 = P0(t87Var.v);
            if (P0 == null) {
                P0 = new qx8(pf6.M0(z ? 2131750993 : 2131750992, null));
                Typeface o = ol.o();
                tn tnVar = P0.a;
                tnVar.x(o);
                tnVar.w(ol.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                P0.a.t(pf6.M0(z ? 2131750993 : 2131750992, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), ol.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new mo2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        t87Var.v = spannableStringBuilder;
        t87 t87Var2 = arrayList.size() > 0 ? (t87) z00.g(1, arrayList) : null;
        if (t87Var2 != null) {
            long j3 = t87Var2.T;
            am6 am6Var = this.G0;
            if (!am6Var.d(j3)) {
                long j4 = t87Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                am6Var.k(j4, Integer.valueOf(i2));
            }
            t87Var.m1 = ((Integer) am6Var.f(t87Var2.T)).intValue();
        }
        return t87Var;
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
        if (!chat.megagroup || this.v0 == null || !ne2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (t87.B1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void K0(t87 t87Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(R.string.AppName, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
        if (t87Var.D == 3) {
            pdVar.U = pf6.M0(2131747896, null);
        } else {
            pdVar.U = pf6.a0(null, null, 2131747923, t87Var.F0().mime_type);
        }
        showDialog(pdVar);
    }

    public final void L0(boolean z) {
        ls lsVar = this.y;
        if (lsVar == null || this.k0) {
            return;
        }
        int K0 = lsVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            X0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (hw6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (hw6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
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
        TLRPC.User X1;
        xg1 xg1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        t87 messageObject = view instanceof ld2 ? ((ld2) view).getMessageObject() : view instanceof em1 ? ((em1) view).getMessageObject() : null;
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
                if (t87.Q4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.s4() || messageObject.J2()) {
                    num = 5;
                    TLRPC.InputStickerSet j1 = t87.j1(messageObject.k);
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
                            boolean z2 = d21.a;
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.I3() || t87.K4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            qe4 fileLoader = xg1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (qe4.O(message2, false, true).exists()) {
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
            xg1Var.Z = messageObject;
            if (xg1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            t87 t87Var = messageObject;
            TLRPC.Chat chat = xg1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        xw5 xw5Var = new xw5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, ne2.V(chat));
                        xw5Var.a2 = false;
                        xw5Var.show();
                        return true;
                    }
                }
                xg1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != xg1Var.getMessagesController().M3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof em1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = xg1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(xg1Var.getThemedColor(xtb.xj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, ol.M(10.0f), ol.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) pf6.M0(2131750952, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) pf6.M0(2131752484, null));
                        spannableStringBuilder.setSpan(new y31(xg1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        t31 I = b41.b0(xg1Var).I(R.raw.msg_antispam, pf6.M0(2131752427, null), ol.H2(pf6.M0(2131752428, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    z00.s(null, 2131745933, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            t87 t87Var2 = xg1Var.Z;
            if (t87Var2.D == 0 || t87Var2.z != null) {
                z00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = xg1Var.Z.L1;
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
                            showDialog(new nab(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        hh5 hh5Var = new hh5(chat.id, 0);
                        TLRPC.ChatFull N0 = xg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            hh5Var.j0(N0);
                            xg1Var.presentFragment(hh5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && ne2.y(13, chat)) {
                        ok2 ok2Var = new ok2(xg1Var.getParentActivity(), chat);
                        ok2Var.r1 = new hg1(xg1Var);
                        xg1Var.showDialog(ok2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = xg1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && t87.M3(messageMedia.webpage.document)) {
                    z00.t(null, 2131745645, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    z00.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(pf6.M0(2131745646, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(pf6.M0(2131745174, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        z00.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(pf6.M0(2131745646, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(pf6.M0(2131745174, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        z00.t(null, 2131745644, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(pf6.M0(2131745646, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(pf6.M0(2131745174, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = xg1Var.Z.k;
                        if (t87.n1(message3) == null || !t87.E3(t87.n1(message3).document)) {
                            arrayList.add(pf6.M0(2131754362, null));
                        } else {
                            arrayList.add(pf6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = xg1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? zg7.s1(xg1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != ygc.h(xg1Var.currentAccount).e() && ix2.r(xg1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            z00.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(xg1Var.Z.k.media.phone_number)) {
                            z00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(pf6.M0(2131752607, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (t87.K4(xg1Var.Z.k)) {
                z00.t(null, 2131745644, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(pf6.M0(2131745174, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (xg1Var.Z.I3()) {
                    z00.t(null, 2131745626, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(pf6.M0(2131745174, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (xg1Var.Z.F0() != null) {
                        if (t87.M3(xg1Var.Z.F0())) {
                            str2 = null;
                            z00.t(null, 2131745645, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        z00.t(str2, 2131745646, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(pf6.M0(2131745174, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        z00.t(null, 2131745644, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            eg1 eg1Var = new eg1(xg1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (ne2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = t87Var.k) != null && message.from_id != null && (X1 = xg1Var.getMessagesController().X1(Long.valueOf(xg1Var.Z.k.from_id.user_id))) != null && !mhc.D(X1)) {
                    xg1Var.getMessagesController().K0(chat, X1, new fv0(xg1Var, arrayList, arrayList3, arrayList2, eg1Var, (byte) 2));
                    return true;
                }
            }
            eg1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        xg1Var.Z = messageObject;
        if (xg1Var.getParentActivity() != null) {
        }
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            gd gdVar = new gd((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = gdVar;
            gdVar.setOutlineProvider(new fj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ux uxVar = new ux(getParentActivity());
            this.f0 = uxVar;
            uxVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, tye.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, tye.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            vg1 vg1Var = this.Y;
            gd gdVar2 = this.e0;
            int i = ol.u;
            vg1Var.addView(gdVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            t87 t87Var = (t87) arrayList4.get(i);
            long j = (t87Var == null || (tL_channelAdminLogEvent2 = t87Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (t87Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                t87Var.m1 = i2;
            }
            int i3 = i + 1;
            t87 t87Var2 = i3 < arrayList4.size() ? (t87) arrayList4.get(i3) : null;
            long j2 = (t87Var2 == null || (tL_channelAdminLogEvent = t87Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(t87Var);
            } else {
                arrayList2.add(t87Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = t87Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((t87) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((t87) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    t87 t87Var3 = (t87) z00.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(t87Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            d1(0, (t87) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        d1(arrayList3.size() - 1, t87Var3);
                        arrayList2.add(t87Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = t87Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        t87Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = t87Var.T;
                    t87 I0 = I0(j3, t87Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(I0);
                }
                if (!arrayList6.isEmpty()) {
                    t87 t87Var4 = (t87) z00.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(I0(t87Var4.T, t87Var4.L1.user_id, arrayList6, true, false));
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
            this.S.addListener(new z81((Object) this, (byte) 4));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void R0(int i) {
        us3 us3Var;
        if (Build.VERSION.SDK_INT < 31 || (us3Var = this.d) == null) {
            return;
        }
        if (b0e.a(i, 4)) {
            o25 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            us3Var.h(e);
        }
        vg1 vg1Var = this.Y;
        Objects.requireNonNull(vg1Var);
        us3Var.e(new js0(vg1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, t87] */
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
        TLRPC.Chat M0;
        File file;
        TLRPC.User X1;
        if (this.Z == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        jg1 jg1Var = this.H0;
        if (jg1Var != null) {
            jg1Var.dismiss();
        }
        t87 t87Var = this.Z;
        if (t87Var != null) {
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
                    String str = t87Var.k.attachPath;
                    if (str != null && str.length() > 0 && !cq1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        qe4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = qe4.O(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || d21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.f0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = t87Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        qe4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File O = qe4.O(message2, false, true);
                        if (O.exists()) {
                            file = O;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            ls lsVar = this.y;
                            if (lsVar != null) {
                                if (lsVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    wb9 wb9Var = (wb9) this.w.L(K0);
                                    if (wb9Var != null) {
                                        this.j0 = wb9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            wtb u = xtb.u(file, this.Z.I0(), null, true);
                            if (u != null) {
                                presentFragment(new nwb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = pf6.M0(R.string.AppName, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M02;
                                pdVar.U = pf6.M0(2131748946, null);
                                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                showDialog(pdVar);
                            }
                        } else if (pf6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = pf6.M0(R.string.AppName, null);
                            pd pdVar2 = alertDialog$Builder2.a;
                            pdVar2.S = M03;
                            pdVar2.U = pf6.M0(2131748947, null);
                            alertDialog$Builder2.j(pf6.M0(2131747545, null), null);
                            showDialog(pdVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = t87Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !cq1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        qe4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = qe4.O(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, pf6.M0(2131745174, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new nab(getParentActivity(), this, t87.j1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !d21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = qe4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.S0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !cq1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    qe4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = qe4.O(message4, false, true).toString();
                                }
                                MediaController.f0(str5, getParentActivity(), this.Z.I3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            zg7.s1(this.currentAccount).D4(this.Z, t87Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new yv2(bundle));
                                    break;
                                case 16:
                                    ol.g(t87Var.k.media.phone_number);
                                    b41.b0(this).i(pf6.M0(2131747009, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(uh3.n(this.a0.peer)));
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
                                                getMessagesController().Z4(chat.id, X12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new x31(this, X12, (byte) 18));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.Z.L1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new bg1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new fg1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && b41.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                b41.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = t87Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !cq1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        qe4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = qe4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || d21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.f0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long Z0 = t87Var.Z0();
                if (0 != Z0) {
                    if (Z0 > 0) {
                        TLRPC.User X13 = zg7.s1(this.currentAccount).X1(Long.valueOf(Z0));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) ix2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (Z0 < 0 && (M0 = zg7.s1(this.currentAccount).M0(Long.valueOf(-Z0))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(t87Var.v)) {
                    spannableStringBuilder.append((CharSequence) t87Var.k.message);
                } else {
                    spannableStringBuilder.append(t87Var.v);
                }
                ol.g(spannableStringBuilder);
                b41.b0(this).i(pf6.M0(2131748332, null)).j();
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(ol.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        vub.h(xtb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), tye.o(-1, 8));
            } else {
                a8 a8Var = new a8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                a8Var.setMinimumWidth(ol.M(200.0f));
                a8Var.j((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    a8Var.d(getThemedColor(xtb.q7), getThemedColor(xtb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8Var.setOnClickListener(new qf((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        ig1 ig1Var = new ig1(this, this.Y.getContext(), (byte) 0);
        ig1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tye.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        ig1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        jg1 jg1Var = new jg1(this, ig1Var);
        this.H0 = jg1Var;
        jg1Var.e = true;
        jg1Var.c = (short) 220;
        jg1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        ig1Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - ig1Var.getMeasuredWidth()) + rect.left) - ol.M(28.0f);
        if (left < ol.M(6.0f)) {
            left = ol.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - ol.M(6.0f)) - ig1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - ol.M(6.0f)) - ig1Var.getMeasuredWidth();
        }
        if (ol.P1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = ol.M(48.0f) + ig1Var.getMeasuredHeight();
        int R = this.Y.R();
        if (R > ol.M(20.0f)) {
            height += R;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > ol.M(240.0f)) {
                i += ol.M(240.0f) - M;
            }
            if (i < this.w.getY() + ol.M(24.0f)) {
                i = (int) (this.w.getY() + ol.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - ol.M(8.0f)) {
                    i = i3 - ol.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : ol.m;
        }
        ig1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().i4(tL_channels_channelParticipants.users, false);
            getMessagesController().b4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                kg1 kg1Var = new kg1();
                kg1Var.user_id = getMessagesController().M3;
                kg1Var.peer = getMessagesController().y1(kg1Var.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new bg1(this, (byte) 1));
                }
                this.v0.add(0, kg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof jb) {
                ((jb) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        t87 t87Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        zg7.s1(this.currentAccount).i4(tL_channels_adminLogResults.users, false);
        zg7.s1(this.currentAccount).b4(tL_channels_adminLogResults.chats, false);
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
            am6 am6Var = this.m0;
            if (am6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                t87 t87Var2 = new t87(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (t87Var2.U >= 0) {
                    am6Var.k(tL_channelAdminLogEvent.id, t87Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            t87 t87Var3 = (t87) arrayList.get(size);
            if (t87Var3 != null && t87Var3.U != 0 && t87Var3.L1() >= 0) {
                this.n0.k(t87Var3.L1(), t87Var3);
            }
            if (t87Var3 != null && (message = t87Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            t87Var = null;
                            break;
                        }
                        if (size != i3) {
                            t87Var = (t87) arrayList.get(i3);
                            if (t87Var.U != 1 && t87Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (t87Var != null) {
                        t87Var3.C = t87Var;
                    }
                }
                arrayList2.add(t87Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            hw6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new fg1(this, b), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        ol.U3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ug1 ug1Var = this.F;
        if (ug1Var != null) {
            ug1Var.f();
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
        zg7.s1(this.currentAccount).i4(tL_channels_adminLogResults.users, false);
        zg7.s1(this.currentAccount).b4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            am6 am6Var = this.m0;
            if (am6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                t87 t87Var = new t87(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (t87Var.U >= 0 && (((tL_channelAdminLogEvent = t87Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !am6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, t87Var);
                    am6Var.k(tL_channelAdminLogEvent2.id, t87Var);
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
        ug1 ug1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                ol.U3(frameLayout, true, 0.3f, true, true);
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
        tL_channels_getAdminLog.channel = zg7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(zg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        g1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new bg1(this, (byte) 3));
        if (!z || (ug1Var = this.F) == null) {
            return;
        }
        ug1Var.f();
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
        tL_channels_getAdminLog.channel = zg7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(zg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new bg1(this, b));
    }

    public final void a1(boolean z) {
        ru ruVar = this.w;
        if (ruVar == null || this.y == null || ruVar.getChildCount() <= 0) {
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
            this.N0 = view instanceof ld2 ? ((ld2) view).getMessageObject().T : view instanceof em1 ? ((em1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.yj));
        hashSet.add(Integer.valueOf(xtb.xj));
        hashSet.add(Integer.valueOf(xtb.wj));
        hashSet.add(Integer.valueOf(xtb.wf));
        hashSet.add(Integer.valueOf(xtb.vf));
        hashSet.add(Integer.valueOf(xtb.Gc));
        hashSet.add(Integer.valueOf(xtb.hf));
        hashSet.add(Integer.valueOf(xtb.Ic));
        hashSet.add(Integer.valueOf(xtb.Hc));
        hashSet.add(Integer.valueOf(xtb.kf));
        hashSet.add(Integer.valueOf(xtb.jf));
        hashSet.add(Integer.valueOf(xtb.md));
        hashSet.add(Integer.valueOf(xtb.af));
        hashSet.add(Integer.valueOf(xtb.ld));
        hashSet.add(Integer.valueOf(xtb.Ze));
        hashSet.add(Integer.valueOf(xtb.Hb));
        hashSet.add(Integer.valueOf(xtb.Fc));
        hashSet.add(Integer.valueOf(xtb.Gb));
        hashSet.add(Integer.valueOf(xtb.Ec));
        hashSet.add(Integer.valueOf(xtb.Rb));
        hashSet.add(Integer.valueOf(xtb.Ld));
        hashSet.add(Integer.valueOf(xtb.Be));
        hashSet.add(Integer.valueOf(xtb.Cc));
        hashSet.add(Integer.valueOf(xtb.Ae));
        hashSet.add(Integer.valueOf(xtb.Bc));
        hashSet.add(Integer.valueOf(xtb.ze));
        hashSet.add(Integer.valueOf(xtb.Ac));
        hashSet.add(Integer.valueOf(xtb.ye));
        hashSet.add(Integer.valueOf(xtb.zc));
        hashSet.add(Integer.valueOf(xtb.xe));
        hashSet.add(Integer.valueOf(xtb.yc));
        hashSet.add(Integer.valueOf(xtb.we));
        hashSet.add(Integer.valueOf(xtb.xc));
        hashSet.add(Integer.valueOf(xtb.ve));
        hashSet.add(Integer.valueOf(xtb.wc));
        hashSet.add(Integer.valueOf(xtb.ue));
        hashSet.add(Integer.valueOf(xtb.vc));
        hashSet.add(Integer.valueOf(xtb.te));
        hashSet.add(Integer.valueOf(xtb.uc));
        hashSet.add(Integer.valueOf(xtb.se));
        hashSet.add(Integer.valueOf(xtb.tc));
        hashSet.add(Integer.valueOf(xtb.re));
        hashSet.add(Integer.valueOf(xtb.sc));
        hashSet.add(Integer.valueOf(xtb.qe));
        hashSet.add(Integer.valueOf(xtb.rc));
        hashSet.add(Integer.valueOf(xtb.pe));
        hashSet.add(Integer.valueOf(xtb.qc));
        hashSet.add(Integer.valueOf(xtb.me));
        hashSet.add(Integer.valueOf(xtb.oe));
        hashSet.add(Integer.valueOf(xtb.ne));
        hashSet.add(Integer.valueOf(xtb.le));
        hashSet.add(Integer.valueOf(xtb.mc));
        hashSet.add(Integer.valueOf(xtb.ke));
        hashSet.add(Integer.valueOf(xtb.lc));
        hashSet.add(Integer.valueOf(xtb.je));
        hashSet.add(Integer.valueOf(xtb.kc));
        hashSet.add(Integer.valueOf(xtb.ie));
        hashSet.add(Integer.valueOf(xtb.cc));
        hashSet.add(Integer.valueOf(xtb.ge));
        hashSet.add(Integer.valueOf(xtb.ec));
        hashSet.add(Integer.valueOf(xtb.fe));
        hashSet.add(Integer.valueOf(xtb.jc));
        hashSet.add(Integer.valueOf(xtb.ee));
        hashSet.add(Integer.valueOf(xtb.be));
        hashSet.add(Integer.valueOf(xtb.ic));
        hashSet.add(Integer.valueOf(xtb.ae));
        hashSet.add(Integer.valueOf(xtb.hc));
        hashSet.add(Integer.valueOf(xtb.Zd));
        hashSet.add(Integer.valueOf(xtb.Yd));
        hashSet.add(Integer.valueOf(xtb.Yb));
        hashSet.add(Integer.valueOf(xtb.Ud));
        hashSet.add(Integer.valueOf(xtb.Xb));
        hashSet.add(Integer.valueOf(xtb.Td));
        hashSet.add(Integer.valueOf(xtb.Sd));
        hashSet.add(Integer.valueOf(xtb.Wb));
        hashSet.add(Integer.valueOf(xtb.Rd));
        hashSet.add(Integer.valueOf(xtb.Vb));
        hashSet.add(Integer.valueOf(xtb.Qd));
        hashSet.add(Integer.valueOf(xtb.Ub));
        hashSet.add(Integer.valueOf(xtb.Pd));
        hashSet.add(Integer.valueOf(xtb.Od));
        hashSet.add(Integer.valueOf(xtb.Md));
        hashSet.add(Integer.valueOf(xtb.Id));
        hashSet.add(Integer.valueOf(xtb.Qb));
        hashSet.add(Integer.valueOf(xtb.Hd));
        hashSet.add(Integer.valueOf(xtb.Pb));
        hashSet.add(Integer.valueOf(xtb.Fd));
        hashSet.add(Integer.valueOf(xtb.Ed));
        hashSet.add(Integer.valueOf(xtb.Dd));
        hashSet.add(Integer.valueOf(xtb.Cd));
        hashSet.add(Integer.valueOf(xtb.Ob));
        hashSet.add(Integer.valueOf(xtb.Bd));
        hashSet.add(Integer.valueOf(xtb.Ad));
        hashSet.add(Integer.valueOf(xtb.zd));
        hashSet.add(Integer.valueOf(xtb.xd));
        hashSet.add(Integer.valueOf(xtb.wd));
        hashSet.add(Integer.valueOf(xtb.qa));
        hashSet.add(Integer.valueOf(xtb.r7));
        hashSet.add(Integer.valueOf(xtb.zb));
        hashSet.add(Integer.valueOf(xtb.vd));
        hashSet.add(Integer.valueOf(xtb.ud));
        hashSet.add(Integer.valueOf(xtb.Nb));
        hashSet.add(Integer.valueOf(xtb.Mb));
        hashSet.add(Integer.valueOf(xtb.td));
        hashSet.add(Integer.valueOf(xtb.sd));
        hashSet.add(Integer.valueOf(xtb.rd));
        hashSet.add(Integer.valueOf(xtb.Lb));
        hashSet.add(Integer.valueOf(xtb.Kb));
        hashSet.add(Integer.valueOf(xtb.qd));
        hashSet.add(Integer.valueOf(xtb.pd));
        hashSet.add(Integer.valueOf(xtb.od));
        hashSet.add(Integer.valueOf(xtb.Jb));
        hashSet.add(Integer.valueOf(xtb.Ib));
        hashSet.add(Integer.valueOf(xtb.jd));
        hashSet.add(Integer.valueOf(xtb.Db));
        hashSet.add(Integer.valueOf(xtb.Cb));
        hashSet.add(Integer.valueOf(xtb.Bb));
        hashSet.add(Integer.valueOf(xtb.Ab));
        hashSet.add(Integer.valueOf(xtb.Yc));
        hashSet.add(Integer.valueOf(xtb.Xc));
        hashSet.add(Integer.valueOf(xtb.Wc));
        hashSet.add(Integer.valueOf(xtb.Vc));
        hashSet.add(Integer.valueOf(xtb.dd));
        hashSet.add(Integer.valueOf(xtb.cd));
        hashSet.add(Integer.valueOf(xtb.bd));
        hashSet.add(Integer.valueOf(xtb.ad));
        hashSet.add(Integer.valueOf(xtb.sb));
        hashSet.add(Integer.valueOf(xtb.wb));
        hashSet.add(Integer.valueOf(xtb.vb));
        hashSet.add(Integer.valueOf(xtb.ub));
        hashSet.add(Integer.valueOf(xtb.rb));
        hashSet.add(Integer.valueOf(xtb.tb));
        hashSet.add(Integer.valueOf(xtb.ta));
        hashSet.add(Integer.valueOf(xtb.Uc));
        hashSet.add(Integer.valueOf(xtb.ra));
        hashSet.add(Integer.valueOf(xtb.o8));
        hashSet.add(Integer.valueOf(xtb.n8));
        hashSet.add(Integer.valueOf(xtb.m8));
        hashSet.add(Integer.valueOf(xtb.l8));
        hashSet.add(Integer.valueOf(xtb.k8));
        hashSet.add(Integer.valueOf(xtb.j8));
        hashSet.add(Integer.valueOf(xtb.i8));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.B8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final int b1(t87 t87Var) {
        ld2 ld2Var = this.K0;
        if (ld2Var != null) {
            ld2Var.xd = 0;
            ld2Var.yd = null;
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
    public final void c1(t87 t87Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        t87 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ug1 ug1Var = this.F;
                int i3 = ug1Var.f;
                if (K0 >= i3 && K0 < ug1Var.h) {
                    t87 t87Var2 = (t87) arrayList.get(K0 - i3);
                    if (t87Var2.U != 1 && t87Var2.L1() != 0 && !t87Var2.q4()) {
                        i2 = K0 - this.F.f;
                        i = (t87Var2.L1() < t87Var.L1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(t87Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            fg1 fg1Var = this.J0;
                            if (fg1Var != null) {
                                ol.r(fg1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = t87Var.L1();
                            int indexOf2 = arrayList.indexOf(t87Var) + this.F.f;
                            i1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof ld2) {
                                    t87 messageObject2 = ((ld2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.L1() == t87Var.L1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        b1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-ol.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.A0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof em1) && (messageObject = ((em1) childAt).getMessageObject()) != null && messageObject.L1() == t87Var.L1()) {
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
                                ld2 ld2Var = this.K0;
                                if (ld2Var == null) {
                                    ld2Var = new ld2(getParentActivity(), this.currentAccount);
                                    this.K0 = ld2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                ld2Var.i6 = chat != null;
                                ld2Var.n6 = ne2.T(chat) && chat.megagroup;
                                r0 = this.K0.r0(t87Var, null, false);
                            }
                            int max = Math.max(-ol.M(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            b1(t87Var);
                            wg1 wg1Var = this.M0;
                            wg1Var.a = t87Var;
                            wg1Var.e = max;
                            e07 e07Var = this.E;
                            e07Var.b = i;
                            wg1Var.b = indexOf2;
                            wg1Var.d = max;
                            wg1Var.c = false;
                            e07Var.o(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(t87Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new ld2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        xtb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!ol.P1());
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        t92 t92Var = new t92(context, null, false, null);
        this.J = t92Var;
        ot1 ot1Var = t92Var.h;
        if (ot1Var != null) {
            ot1Var.setTextSizePx(ol.M(17.5f));
        }
        ot1 ot1Var2 = t92Var.r;
        if (ot1Var2 != null) {
            ot1Var2.setTextSizePx(ol.M(13.5f));
        }
        t92Var.m0 = true;
        this.J.setOccupyStatusBar(!ol.P1());
        this.actionBar.addView(this.J, 0, tye.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.w().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new o20(this, b2);
        this.O = a;
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        t92 t92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        t92Var2.setTitle(chat.title);
        this.J.setSubtitle(pf6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        ng1 ng1Var = new ng1(this, context);
        this.fragmentView = ng1Var;
        this.Y = ng1Var;
        ng1Var.setOccupyStatusBar(!ol.P1());
        this.Y.W(xtb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        nm0 o = i0e.o(this.resourceProvider);
        im0 im0Var = this.c;
        aVar.T(im0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, tye.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new uz9(this.M, this.Y, ol.M(12.0f), xtb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, tye.t(54, 54, 17, 16, 20, 16, -4));
        xb xbVar = new xb(context, (byte) 14);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = xtb.Zc;
        vub.X(xbVar2, i2, null);
        this.M.setPadding(ol.M(8.0f), ol.M(5.0f), ol.M(8.0f), ol.M(5.0f));
        this.K.addView(this.M, tye.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, tye.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ru ruVar = new ru((byte) 5, context, (Object) this);
        this.w = ruVar;
        ruVar.setOnItemClickListener(new if9(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ru ruVar2 = this.w;
        ug1 ug1Var = new ug1(this, context);
        this.F = ug1Var;
        ruVar2.setAdapter(ug1Var);
        this.w.setClipToPadding(false);
        ru ruVar3 = this.w;
        int i3 = ol.m;
        int i4 = this.e;
        ruVar3.setPadding(0, ol.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, ol.M(60.0f) + i4 + ol.n);
        ru ruVar4 = this.w;
        og1 og1Var = new og1(this, this.w, this.resourceProvider);
        this.E0 = og1Var;
        ruVar4.setItemAnimator(og1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ls lsVar = new ls(this);
        this.y = lsVar;
        lsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        e07 e07Var = new e07(this.w, this.y);
        this.E = e07Var;
        e07Var.n = new cg1(this);
        e07Var.r = this.M0;
        this.Y.addView(this.w, tye.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        k02 k02Var = new k02(context);
        this.X = k02Var;
        k02Var.setup(this.b);
        this.X.setFadeZoneTop(ol.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ol.m);
        this.X.setFadeHeightTop(ol.M(60.0f));
        this.X.setFadeZoneBottom(ol.M(7.0f) + ol.M(44.0f) + ol.M(9.0f) + ol.n);
        this.X.setFadeHeightBottom(ol.M(60.0f));
        this.Y.addView(this.X, tye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, tye.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new uz9(this.r, this.Y, ol.M(18.0f), xtb.f2));
        this.n.addView(this.r, tye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(ol.M(28.0f));
        this.s.setProgressColor(xtb.w0(null, i2, false));
        this.n.addView(this.s, tye.e(32, 32, 17));
        em1 em1Var = new em1(context);
        this.N = em1Var;
        em1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, tye.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        stb stbVar = this.resourceProvider;
        hw1 hw1Var = new hw1(context, stbVar, i0e.b(stbVar), im0Var);
        this.H = hw1Var;
        hw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-ol.n);
        this.H.c(4, true, false);
        hw1 hw1Var2 = this.H;
        gm0 c = hw1Var2.n.c(hw1Var2, null, false);
        c.q(hw1Var2.r);
        op8.r(c, ol.M(22.0f), 6.0f);
        hw1Var2.w = c;
        this.Y.addView(this.H, tye.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: gg1
            public final /* synthetic */ xg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                xg1 xg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (xg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(xg1Var, xg1Var.w0, xg1Var.y0, xg1Var.f.megagroup);
                            jbVar.U0(xg1Var.v0);
                            jbVar.X1 = new cg1(xg1Var);
                            xg1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        boolean z = xg1Var.f.megagroup;
                        pd pdVar = alertDialog$Builder.a;
                        if (z) {
                            pdVar.U = ol.T2(pf6.M0(2131750934, null));
                        } else {
                            pdVar.U = ol.T2(pf6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                        pdVar.S = pf6.M0(2131750932, null);
                        xg1Var.showDialog(pdVar);
                        break;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            ol.u1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ky0) qj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(ol.o());
        vub.X(this.G, xtb.sf, null);
        this.G.setText(pf6.M0(2131745698, null));
        this.G.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        this.H.getContainer().addView(this.G, tye.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: gg1
            public final /* synthetic */ xg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                xg1 xg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (xg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(xg1Var, xg1Var.w0, xg1Var.y0, xg1Var.f.megagroup);
                            jbVar.U0(xg1Var.v0);
                            jbVar.X1 = new cg1(xg1Var);
                            xg1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        boolean z = xg1Var.f.megagroup;
                        pd pdVar = alertDialog$Builder.a;
                        if (z) {
                            pdVar.U = ol.T2(pf6.M0(2131750934, null));
                        } else {
                            pdVar.U = ol.T2(pf6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                        pdVar.S = pf6.M0(2131750932, null);
                        xg1Var.showDialog(pdVar);
                        break;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            ol.u1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ky0) qj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, ol.M(3.0f), 0, 0);
        this.Y.addView(this.b0, tye.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        vub.s(this.c0, xtb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, tye.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: gg1
            public final /* synthetic */ xg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                xg1 xg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (xg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(xg1Var, xg1Var.w0, xg1Var.y0, xg1Var.f.megagroup);
                            jbVar.U0(xg1Var.v0);
                            jbVar.X1 = new cg1(xg1Var);
                            xg1Var.showDialog(jbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        boolean z = xg1Var.f.megagroup;
                        pd pdVar = alertDialog$Builder.a;
                        if (z) {
                            pdVar.U = ol.T2(pf6.M0(2131750934, null));
                        } else {
                            pdVar.U = ol.T2(pf6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                        pdVar.S = pf6.M0(2131750932, null);
                        xg1Var.showDialog(pdVar);
                        break;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            ol.u1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ky0) qj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        ura uraVar = new ura(context);
        this.d0 = uraVar;
        vub.W(uraVar, xtb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(ol.o());
        this.b0.addView(this.d0, tye.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            ol.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            ol.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        ru ruVar5 = this.w;
        ruVar5.X1 = true;
        ruVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(ol.M(51.0f));
        this.Y.addView(this.x, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ld2 ld2Var;
        t87 messageObject;
        ld2 ld2Var2;
        t87 messageObject2;
        ld2 ld2Var3;
        t87 messageObject3;
        boolean z;
        if (i == es7.l4) {
            ru ruVar = this.w;
            if (ruVar != null) {
                ruVar.m1();
                return;
            }
            return;
        }
        if (i != es7.h2) {
            if (i == es7.f2 || i == es7.g2) {
                ru ruVar2 = this.w;
                if (ruVar2 != null) {
                    int childCount = ruVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null) {
                            if (t87.Q4(messageObject.k) || messageObject.I3()) {
                                ld2Var.S3(false, true, false);
                            } else if (messageObject.g4() && !MediaController.y().G(messageObject)) {
                                ld2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != es7.e2) {
                if (i != es7.C4 || this.fragmentView == null) {
                    return;
                }
                this.Y.W(xtb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.m1();
                return;
            }
            Integer num = (Integer) objArr[0];
            ru ruVar3 = this.w;
            if (ruVar3 != null) {
                int childCount2 = ruVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof ld2) && (messageObject2 = (ld2Var2 = (ld2) childAt2).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                        t87 t87Var = MediaController.y().v0;
                        if (t87Var != null) {
                            messageObject2.b0 = t87Var.b0;
                            messageObject2.i0 = t87Var.i0;
                            messageObject2.j0 = t87Var.j0;
                            ld2Var2.X3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((t87) objArr[0]).g4()) {
            MediaController.y().r0(N0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof ld2) {
                    ld2 ld2Var4 = (ld2) childAt3;
                    t87 messageObject4 = ld2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.g4() && MediaController.y().G(messageObject4)) {
                        ImageReceiver photoImage = ld2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(ld2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                t87 t87Var2 = MediaController.y().v0;
                if (z) {
                    MediaController.y().l0(true);
                } else {
                    this.e0.setTranslationY((-ol.u) - 100);
                    this.fragmentView.invalidate();
                    if (t87Var2 != null && t87Var2.g4() && (this.W || MediaController.y().I0 != null)) {
                        MediaController.y().l0(false);
                    }
                }
            }
        }
        ru ruVar4 = this.w;
        if (ruVar4 != null) {
            int childCount4 = ruVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof ld2) && (messageObject3 = (ld2Var3 = (ld2) childAt4).getMessageObject()) != null) {
                    if (t87.Q4(messageObject3.k) || messageObject3.I3()) {
                        ld2Var3.S3(false, true, false);
                    } else if (messageObject3.g4()) {
                        ld2Var3.p0(null, false);
                        if (!MediaController.y().G(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.G5();
                            ld2Var3.invalidate();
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
        zg7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        xw5 xw5Var = new xw5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ne2.T(chat));
        xw5Var.Z1 = new mg1(this);
        xw5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(ol.M(8.0f), ol.M(3.0f), ol.M(8.0f), ol.M(3.0f));
            this.M.setText(ol.T2(pf6.M0(2131747919, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(ol.M(8.0f), ol.M(3.0f), ol.M(8.0f), ol.M(3.0f));
            this.M.setText(ol.T2(pf6.M0(2131747918, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        boolean z = this.f.megagroup;
        xb xbVar = this.M;
        if (z) {
            SpannableStringBuilder T2 = ol.T2(pf6.M0(2131750969, null));
            f1(T2);
            xbVar.setText(T2);
        } else {
            SpannableStringBuilder T22 = ol.T2(pf6.M0(2131750968, null));
            f1(T22);
            xbVar.setText(T22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ee));
        arrayList.add(new xub(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.G8));
        arrayList.add(new xub(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.E8));
        arrayList.add(new xub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.F8));
        arrayList.add(new xub(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.A8));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Sb));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Nd));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Tb));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Vd));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Zb));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Wd));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.ac));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.nc));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.pc));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.oc));
        arrayList.add(new xub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.gf));
        arrayList.add(new xub(this.w, 131072, new Class[]{rg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (wub) null, xtb.xf));
        View view = this.r;
        int i = xtb.cd;
        arrayList.add(new xub(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        return arrayList;
    }

    public final void h1() {
        ru ruVar = this.w;
        if (ruVar == null) {
            return;
        }
        int childCount = ruVar.getChildCount();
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
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                td2Var.f = y;
                td2Var.h = backgroundSizeY;
            } else if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                int top = ld2Var.getTop();
                ld2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = ld2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                ld2Var.E3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - ol.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                t87 messageObject = ld2Var.getMessageObject();
                if (this.e0 != null && messageObject.g4() && MediaController.y().G(messageObject)) {
                    ImageReceiver photoImage = ld2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof em1) {
                em1 em1Var = (em1) childAt;
                em1Var.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (em1Var.T()) {
                    em1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof ld2) || (childAt instanceof em1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                og1 og1Var = this.E0;
                if ((og1Var == null || (!og1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof em1) && ((em1) childAt).getMessageObject().l0) {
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
        gd gdVar = this.e0;
        if (gdVar != null) {
            if (z2) {
                MediaController.y().l0(true);
            } else {
                gdVar.setTranslationY((-ol.u) - 100);
                this.fragmentView.invalidate();
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null && t87Var.g4() && this.W) {
                    MediaController.y().l0(false);
                }
            }
        }
        if (view != null) {
            this.N.i0((view instanceof ld2 ? ((ld2) view).getMessageObject() : ((em1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof ld2) && !(view3 instanceof em1)) {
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
        ru ruVar = this.w;
        if (ruVar != null) {
            int childCount = ruVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    t87 messageObject = ld2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.B()) {
                            ld2Var.setDrawSelectionBackground(false);
                            ld2Var.m3(false, true);
                            ld2Var.o3(false, false, true);
                        }
                        ld2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            fg1 fg1Var = this.J0;
                            if (fg1Var != null) {
                                ol.r(fg1Var);
                            }
                            fg1 fg1Var2 = new fg1(this, b);
                            this.J0 = fg1Var2;
                            ol.e3(fg1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            ld2Var.v3(null);
                        } else {
                            ld2Var.v3(this.x0);
                        }
                        ld2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    em1Var.setMessageObject(em1Var.getMessageObject());
                    em1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        es7.e().b(this, es7.l4);
        es7.f(this.currentAccount).b(this, es7.h2);
        es7.f(this.currentAccount).b(this, es7.g2);
        es7.f(this.currentAccount).b(this, es7.f2);
        es7.f(this.currentAccount).b(this, es7.e2);
        es7.e().b(this, es7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = zg7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = es7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new bg1(this, b)), this.classGuid);
        setBulletinDelegate(new nz(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.l4);
        es7.f(this.currentAccount).n(this, es7.h2);
        es7.f(this.currentAccount).n(this, es7.g2);
        es7.f(this.currentAccount).n(this, es7.f2);
        es7.f(this.currentAccount).n(this, es7.e2);
        es7.e().n(this, es7.C4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vg1 vg1Var = this.Y;
        if (vg1Var != null) {
            e2d e2dVar = vg1Var.w;
            if (e2dVar != null) {
                e2dVar.b(false);
            }
            vg1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        qk4 qk4Var = qk4.f;
        if (qk4Var == null || !qk4Var.a) {
            return;
        }
        qk4 t = qk4.t();
        if (t.a) {
            qc0 qc0Var = (qc0) t.d;
            int i = ad0.G;
            qc0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.y().r0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        vg1 vg1Var = this.Y;
        if (vg1Var != null) {
            e2d e2dVar = vg1Var.w;
            if (e2dVar != null) {
                e2dVar.b(true);
            }
            vg1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            ug1 ug1Var = this.F;
            if (ug1Var != null) {
                ug1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xtb.w0(null, xtb.Zc, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
