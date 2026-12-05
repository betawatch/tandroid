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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class w99 extends FrameLayout implements evb {
    public static final ka7 I;
    public static final ka7 J;
    public static final ka7 K;
    public static final ka7 L;
    public long E;
    public final o92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final v99 c;
    public final dg0 d;
    public final gta e;
    public final bf0 f;
    public final bf0 h;
    public int n;
    public final pc0 r;
    public final View s;
    public final i9b w;
    public final hvb x;
    public final boolean y;

    static {
        int i = lvb.y6;
        I = new ka7(R.drawable.msg_mini_checks, i);
        ka7 ka7Var = new ka7(R.drawable.msg_reactions, i);
        ka7Var.g = 16;
        ka7Var.h = 16;
        ka7Var.i = 5.66f;
        J = ka7Var;
        int i2 = lvb.Yk;
        K = new ka7(R.drawable.mini_repost_story, i2);
        L = new ka7(R.drawable.mini_forward_story, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w99(int i, int i2, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        float f2;
        this.r = new pc0((hvb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = hvbVar;
        this.F = new o92(this, hvbVar);
        setLayoutParams(new ge9(-1, pl.M(50.0f)));
        int i3 = i == 1 ? 48 : 34;
        v99 v99Var = new v99(this, context, i);
        this.c = v99Var;
        float f3 = i3;
        v99Var.setRoundRadius(pl.M(f3));
        addView(v99Var, j0f.i(f3, f3, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        dg0 dg0Var = new dg0(context, (byte) 4);
        this.d = dg0Var;
        rt7.i(dg0Var);
        dg0Var.setTextSize(16);
        jwb.W(dg0Var, lvb.E8, hvbVar);
        dg0Var.setEllipsizeByGradient(true);
        dg0Var.setImportantForAccessibility(2);
        dg0Var.setRightPadding(pl.M(30.0f));
        dg0Var.setTranslationX(ag6.a0 ? pl.M(30.0f) : 0.0f);
        dg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f = 7.66f;
            f2 = 73.0f;
        } else {
            f = 5.33f;
            f2 = 55.0f;
        }
        float f4 = f2;
        addView(dg0Var, j0f.i(-1.0f, -2.0f, 55, f4, f, 12.0f, 0.0f));
        i9b i9bVar = new i9b(this);
        this.w = i9bVar;
        dg0Var.setDrawablePadding(pl.M(3.0f));
        dg0Var.i(i9bVar.a);
        gta gtaVar = new gta(context);
        this.e = gtaVar;
        gtaVar.setTextSize(13);
        jwb.W(gtaVar, lvb.y6, hvbVar);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.setImportantForAccessibility(2);
        gtaVar.setTranslationX(ag6.a0 ? pl.M(30.0f) : 0.0f);
        addView(gtaVar, j0f.i(-1.0f, -2.0f, 55, f4, i == 1 ? 24.0f : 19.0f, 20.0f, 0.0f));
        if (z2) {
            bf0 bf0Var = new bf0(context);
            this.f = bf0Var;
            addView(bf0Var, j0f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            bf0 bf0Var2 = new bf0(context);
            this.h = bf0Var2;
            addView(bf0Var2, j0f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(lvb.L0(false));
            addView(view, j0f.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        if (!z) {
            this.G = f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new e49(this, (byte) 3));
        this.H.addListener(new u7(this, f, (byte) 6));
        this.H.setInterpolator(j63.h);
        this.H.setDuration(420L);
        this.H.start();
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, w99] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, gta] */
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
        pc0 pc0Var;
        TLRPC.User user2 = user == null ? chat : user;
        if (user2 == null) {
            return;
        }
        int i = this.y ? lvb.G6 : lvb.z9;
        hvb hvbVar = this.x;
        this.w.b(user, chat, lvb.v0(i, hvbVar), false);
        pc0 pc0Var2 = this.r;
        pc0Var2.o(user2);
        dg0 dg0Var = this.d;
        if (user == null) {
            this.E = -chat.id;
            dg0Var.k(chat.title);
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                ?? r1 = chatPhoto.strippedBitmap;
                pc0Var = r1;
            }
            int i2 = this.b;
            this.c.n(lr5.m(i2, 1, user2), "50_50", pc0Var2, user2);
            bf0 bf0Var = this.f;
            if (!z) {
            }
            bf0 bf0Var2 = this.h;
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
            dg0Var.setRightPadding(pl.M(z5 ? 30.0f : 0.0f));
            dg0Var.setTranslationX((z5 || !ag6.a0) ? 0.0f : pl.M(30.0f));
            ((ViewGroup.MarginLayoutParams) r6.getLayoutParams()).rightMargin = pl.M((z5 || ag6.a0) ? 12.0f : 36.0f);
            if (z5) {
            }
            r6.setTranslationX(f);
        }
        this.E = user.id;
        dg0Var.k(bjc.r(user));
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null) {
            ?? r12 = userProfilePhoto.strippedBitmap;
            pc0Var = r12;
        }
        int i22 = this.b;
        this.c.n(lr5.m(i22, 1, user2), "50_50", pc0Var2, user2);
        bf0 bf0Var3 = this.f;
        if (!z) {
            if (bf0Var3 != null) {
                bf0Var3.setAnimatedEmojiDrawable(null);
            }
            Drawable mutate = getContext().getDrawable(R.drawable.media_like_active).mutate();
            bf0Var3.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
            bf0Var3.setImageDrawable(mutate);
            a0 = ag6.a0("AccDescrLike", null, 2131754846, new Object[0]);
            z5 = true;
        } else if (reaction != null) {
            nb9 d = nb9.d(reaction);
            if (d.f != null) {
                if (bf0Var3 != null) {
                    bf0Var3.setAnimatedEmojiDrawable(null);
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i22).r.get(d.f);
                if (bf0Var3 != null) {
                    if (tL_availableReaction != null) {
                        bf0Var3.o(lr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", nr3.d(tL_availableReaction.static_icon.thumbs, lvb.a7, 1.0f, false), tL_availableReaction);
                        z6 = true;
                    } else {
                        bf0Var3.setImageDrawable(null);
                        z6 = false;
                    }
                    bf0Var3.setColorFilter(null);
                } else {
                    z6 = false;
                }
            } else {
                em emVar = new em(0, i22, d.g);
                emVar.setColorFilter(lvb.n0(hvbVar));
                if (bf0Var3 != null) {
                    bf0Var3.setAnimatedEmojiDrawable(emVar);
                }
                z6 = true;
            }
            CharSequence text = dg0Var.getText();
            Object obj = d.f;
            if (obj == null) {
                obj = reaction;
            }
            z5 = z6;
            a0 = ag6.a0("AccDescrReactedWith", null, 2131754786, text, obj);
        } else {
            if (bf0Var3 != null) {
                bf0Var3.setAnimatedEmojiDrawable(null);
                bf0Var3.setImageDrawable(null);
            }
            a0 = ag6.a0("AccDescrPersonHasSeen", null, 2131754807, dg0Var.getText());
            z5 = false;
        }
        bf0 bf0Var22 = this.h;
        if (storyItem == null) {
            this.n = storyItem.id;
            if (bf0Var22 != null) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null) {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null) {
                        str = null;
                        j2 = 0;
                        bf0Var22.j(lr5.i(ze4.x(photo.sizes, 35, false, null, true), storyItem.media.photo), "22_35", null, null, -1, storyItem);
                    } else {
                        str = null;
                        j2 = 0;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            bf0Var22.j(lr5.c(ze4.x(document.thumbs, 35, false, null, true), storyItem.media.document), "22_35", null, null, -1, storyItem);
                        }
                    }
                } else {
                    str = null;
                    j2 = 0;
                }
                bf0Var22.setRoundRadius(pl.M(3.33f));
            } else {
                str = null;
                j2 = 0;
            }
            if (j <= j2) {
                j3 = storyItem.date;
                if (j3 != j2) {
                    StringBuilder l = a10.l(a0, " ");
                    l.append(ag6.O(j3));
                    a0 = l.toString();
                }
                setContentDescription(a0);
                f = 0.0f;
                ?? r62 = this.e;
                if (j3 != j2) {
                    r62.setVisibility(0);
                    ka7 ka7Var = storyItem != null ? z2 ? L : K : z3 ? I : J;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(ka7Var.a(getContext(), hvbVar));
                    spannableStringBuilder.append((CharSequence) ag6.O(j3));
                    if (z2 || storyItem == null) {
                        f2 = 9.0f;
                    } else {
                        f2 = 9.0f;
                        if (!TextUtils.isEmpty(storyItem.caption)) {
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            spannableStringBuilder.append((CharSequence) ".");
                            qr3 qr3Var = new qr3();
                            qr3Var.c = 2.33333f;
                            qr3Var.b = pl.M(5.0f);
                            spannableStringBuilder.setSpan(qr3Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\u2004");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) ag6.M0(2131744085, str));
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length, spannableStringBuilder.length(), 33);
                            r62.l(spannableStringBuilder, false);
                            r62.setTranslationY(z3 ? pl.M(-1.0f) : 0.0f);
                            dg0Var.setTranslationY(0.0f);
                            if (z4) {
                                dg0Var.setTranslationY(pl.M(f2));
                                dg0Var.animate().translationY(0.0f);
                                r62.setAlpha(0.0f);
                                r62.animate().alpha(1.0f);
                            }
                        }
                    }
                    if (!z2 && storyItem != null && (storyFwdHeader = storyItem.fwd_from) != null && storyFwdHeader.modified) {
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        spannableStringBuilder.append((CharSequence) ".");
                        qr3 qr3Var2 = new qr3();
                        qr3Var2.c = 2.33333f;
                        qr3Var2.b = pl.M(5.0f);
                        spannableStringBuilder.setSpan(qr3Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) "\u2004");
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) "edited");
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.95f), length2, spannableStringBuilder.length(), 33);
                    }
                    r62.l(spannableStringBuilder, false);
                    r62.setTranslationY(z3 ? pl.M(-1.0f) : 0.0f);
                    dg0Var.setTranslationY(0.0f);
                    if (z4) {
                    }
                } else {
                    r62.setVisibility(8);
                    dg0Var.setTranslationY(pl.M(9.0f));
                }
                dg0Var.setRightPadding(pl.M(z5 ? 30.0f : 0.0f));
                dg0Var.setTranslationX((z5 || !ag6.a0) ? 0.0f : pl.M(30.0f));
                ((ViewGroup.MarginLayoutParams) r62.getLayoutParams()).rightMargin = pl.M((z5 || ag6.a0) ? 12.0f : 36.0f);
                if (z5 && ag6.a0) {
                    f = pl.M(30.0f);
                }
                r62.setTranslationX(f);
            }
        } else {
            str = null;
            j2 = 0;
            this.n = -1;
            if (bf0Var22 != null) {
                bf0Var22.setImageDrawable(null);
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
        dg0Var.setRightPadding(pl.M(z5 ? 30.0f : 0.0f));
        dg0Var.setTranslationX((z5 || !ag6.a0) ? 0.0f : pl.M(30.0f));
        ((ViewGroup.MarginLayoutParams) r622.getLayoutParams()).rightMargin = pl.M((z5 || ag6.a0) ? 12.0f : 36.0f);
        if (z5) {
            f = pl.M(30.0f);
        }
        r622.setTranslationX(f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.G < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.G * 255.0f), 31);
            z = true;
        } else {
            z = false;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            float M = pl.M(this.y ? 73.0f : 55.0f);
            boolean z2 = ag6.a0;
            hvb hvbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, lvb.U0("paintDivider", hvbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, lvb.U0("paintDivider", hvbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public hvb getResourcesProvider() {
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
        this.F.g();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(!this.y ? 50 : 58), TLObject.FLAG_30));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = e97.C1(messagePeerReaction.peer_id);
        int i = this.b;
        if (C1 > 0) {
            user = kh7.s1(i).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = kh7.s1(i).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override // evb
    public final void updateColors() {
        i9b i9bVar = this.w;
        if (i9bVar != null) {
            try {
                cm cmVar = i9bVar.a;
                if (!(cmVar != null) || cmVar.G == null) {
                    return;
                }
                cmVar.k(Integer.valueOf(lvb.v0(this.y ? lvb.G6 : lvb.z9, this.x)));
                dg0 dg0Var = this.d;
                if (dg0Var != null) {
                    dg0Var.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
