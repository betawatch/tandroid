// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class yj9 extends FrameLayout implements w6c {
    public static final wi7 L;
    public static final wi7 M;
    public static final wi7 N;
    public static final wi7 O;
    public long H;
    public final xb2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final xj9 c;
    public final ai0 d;
    public final q4b e;
    public final yg0 f;
    public final yg0 h;
    public int n;
    public final le0 r;
    public final View s;
    public final skb w;
    public final z6c x;
    public final boolean y;

    static {
        int i = d7c.s6;
        L = new wi7(R.drawable.msg_mini_checks, i);
        wi7 wi7Var = new wi7(R.drawable.msg_reactions, i);
        wi7Var.g = 16;
        wi7Var.h = 16;
        wi7Var.i = 5.66f;
        M = wi7Var;
        int i2 = d7c.Qk;
        N = new wi7(R.drawable.mini_repost_story, i2);
        O = new wi7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yj9(int i, int i2, z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new le0((z6c) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = z6cVar;
        this.I = new xb2(this, z6cVar);
        setLayoutParams(new ho9(-1, cn.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        xj9 xj9Var = new xj9(this, context, i);
        this.c = xj9Var;
        float f3 = i3;
        xj9Var.setRoundRadius(cn.M(f3));
        addView(xj9Var, eff.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ai0 ai0Var = new ai0(context, (byte) 4);
        this.d = ai0Var;
        v28.i(ai0Var);
        ai0Var.setTextSize(16);
        f8c.W(ai0Var, d7c.y8, z6cVar);
        ai0Var.setEllipsizeByGradient(true);
        ai0Var.setImportantForAccessibility(2);
        ai0Var.setRightPadding(cn.M(30.0f));
        ai0Var.setTranslationX(uo6.a0 ? cn.M(30.0f) : 0.0f);
        ai0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(ai0Var, eff.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        skb skbVar = new skb(this);
        this.w = skbVar;
        ai0Var.setDrawablePadding(cn.M(3.0f));
        ai0Var.i(skbVar.a);
        q4b q4bVar = new q4b(context);
        this.e = q4bVar;
        q4bVar.setTextSize(13);
        f8c.W(q4bVar, d7c.s6, z6cVar);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.setImportantForAccessibility(2);
        q4bVar.setTranslationX(uo6.a0 ? cn.M(30.0f) : 0.0f);
        addView(q4bVar, eff.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            yg0 yg0Var = new yg0(context);
            this.f = yg0Var;
            addView(yg0Var, eff.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            yg0 yg0Var2 = new yg0(context);
            this.h = yg0Var2;
            addView(yg0Var2, eff.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(d7c.L0(false));
            addView(view, eff.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        if (!z) {
            this.J = f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new j69(this, (byte) 9));
        this.K.addListener(new v7(this, f, (byte) 6));
        this.K.setInterpolator(k93.h);
        this.K.setDuration(420L);
        this.K.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0053, code lost:
    
        if (r1 != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r1 != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0199  */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, yj9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, q4b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.User user, TLRPC.Chat chat, TLRPC.Reaction reaction, boolean z, long j, TL_stories.StoryItem storyItem, boolean z2, boolean z3, boolean z4) {
        String a0;
        boolean z5;
        boolean z6;
        String str;
        long j2;
        long j3;
        float f;
        float f2;
        TL_stories.StoryFwdHeader storyFwdHeader;
        le0 le0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? d7c.A6 : d7c.t9;
        z6c z6cVar = this.x;
        this.w.b(user, chat, d7c.u0(i, z6cVar), false);
        le0 le0Var2 = this.r;
        le0Var2.o(user2);
        ai0 ai0Var = this.d;
        if (user == null) {
            this.H = -chat.id;
            ai0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                le0Var = r1;
            }
            int i2 = this.b;
            this.c.m(tz5.m(i2, 1, user2), "50_50", le0Var2, user2);
            yg0 yg0Var = this.f;
            if (!z) {
            }
            yg0 yg0Var2 = this.h;
            if (storyItem == null) {
            }
            j3 = j;
            if (j3 != j2) {
            }
            setContentDescription(a0);
            f = 0.0f;
            ?? r6 = this.e;
            if (j3 != j2) {
            }
            ai0Var.setRightPadding(cn.M(z5 ? 30.0f : 0.0f));
            ai0Var.setTranslationX((z5 || !uo6.a0) ? 0.0f : cn.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = cn.M((z5 || uo6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.H = user.id;
        ai0Var.k(lvc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            le0Var = r12;
        }
        int i22 = this.b;
        this.c.m(tz5.m(i22, 1, user2), "50_50", le0Var2, user2);
        yg0 yg0Var3 = this.f;
        if (!z) {
            if (yg0Var3 != null) {
                yg0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            yg0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            yg0Var3.setImageDrawable(mutate);
            a0 = uo6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            pl9 d = pl9.d(reaction);
            if (d.f != null) {
                if (yg0Var3 != null) {
                    yg0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i22).r.get(d.f);
                if (yg0Var3 != null) {
                    if (tL_availableReaction != null) {
                        yg0Var3.o(tz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", fw3.d(tL_availableReaction.static_icon.thumbs, d7c.U6, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        yg0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    yg0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                rn rnVar = new rn(0, i22, d.g);
                rnVar.setColorFilter(d7c.m0(z6cVar));
                if (yg0Var3 != null) {
                    yg0Var3.setAnimatedEmojiDrawable(rnVar);
                }
                z6 = true;
            }
            CharSequence text = ai0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = uo6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (yg0Var3 != null) {
                yg0Var3.setAnimatedEmojiDrawable(null);
                yg0Var3.setImageDrawable(null);
            }
            a0 = uo6.a0("AccDescrPersonHasSeen", null, 2131754807, ai0Var.getText());
            z5 = false;
        }
        yg0 yg0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (yg0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        yg0Var22.j(tz5.i(mk4.y(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            yg0Var22.j(tz5.c(mk4.y(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                yg0Var22.setRoundRadius(cn.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = y50.l(a0, " ");
                    l.append(uo6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    wi7 wi7Var = storyItem != null ? z2 ? O : N : z3 ? L : M;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(wi7Var.a(getContext(), z6cVar));
                    spannableStringBuilder.append((CharSequence) uo6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            iw3 iw3Var = new iw3();
                            iw3Var.c = 2.33333f;
                            iw3Var.b = cn.M(5.0f);
                            spannableStringBuilder.setSpan(iw3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131743940, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? cn.M(-1.0f) : 0.0f);
                            ai0Var.setTranslationY(0.0f);
                            if (z4) {
                                ai0Var.setTranslationY(cn.M(f2));
                                ai0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        iw3 iw3Var2 = new iw3();
                        iw3Var2.c = 2.33333f;
                        iw3Var2.b = cn.M(5.0f);
                        spannableStringBuilder.setSpan(iw3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? cn.M(-1.0f) : 0.0f);
                    ai0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    ai0Var.setTranslationY(cn.M(9.0f));
                }
                ai0Var.setRightPadding(cn.M(z5 ? 30.0f : 0.0f));
                ai0Var.setTranslationX((z5 || !uo6.a0) ? 0.0f : cn.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = cn.M((z5 || uo6.a0) ? 12.0f : 36.0f);
                if (z5 && uo6.a0) {
                    f = cn.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (yg0Var22 != null) {
                yg0Var22.setImageDrawable(null);
            }
        }
        j3 = j;
        if (j3 != j2) {
        }
        setContentDescription(a0);
        f = 0.0f;
        ?? r622 = this.e;
        if (j3 != j2) {
        }
        ai0Var.setRightPadding(cn.M(z5 ? 30.0f : 0.0f));
        ai0Var.setTranslationX((z5 || !uo6.a0) ? 0.0f : cn.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = cn.M((z5 || uo6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = cn.M(30.0f);
        }
        r622.setTranslationX(f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.J < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.J * 255.0f), 31);
            z = true;
        } else {
            z = false;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            float M2 = cn.M(this.y ? 73.0f : 55.0f);
            boolean z2 = uo6.a0;
            z6c z6cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, d7c.V0(z6cVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.V0(z6cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public z6c getResourcesProvider() {
        return this.x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.a.b();
        this.I.g();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat O0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long F1 = qh7.F1(messagePeerReaction.peer_id);
        int i = this.b;
        if (F1 > 0) {
            user = cq7.w1(i).b2(Long.valueOf(F1));
            O0 = null;
        } else {
            O0 = cq7.w1(i).O0(Long.valueOf(-F1));
            user = null;
        }
        c(user, O0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // w6c
    public final void updateColors() {
        skb skbVar = this.w;
        if (skbVar != null) {
            try {
                pn pnVar = skbVar.a;
                if (!(pnVar != null) || pnVar.J == null) {
                    return;
                }
                pnVar.k(Integer.valueOf(d7c.u0(this.y ? d7c.A6 : d7c.t9, this.x)));
                ai0 ai0Var = this.d;
                if (ai0Var != null) {
                    ai0Var.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
