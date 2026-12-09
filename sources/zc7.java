// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class zc7 extends e implements zu7 {
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final qt S;
    public la9 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final va7 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public vc7 c0;
    public xc7 d;
    public wg0 d0;
    public n54 e;
    public final boolean e0;
    public hf9 f;
    public eab f0;
    public ra6 h;
    public final pa7 n;
    public t9b r;
    public t9b s;
    public final hr w;
    public gab x;
    public final ArrayList y;

    public zc7(pa7 pa7Var) {
        super(null);
        long j;
        this.w = new hr(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qt(0);
        this.a0 = new va7(this, (byte) 1);
        this.n = pa7Var;
        if (pa7Var.k.fwd_from == null) {
            j = pa7Var.x0();
            this.b = j;
            this.c = pa7Var.f1();
        } else {
            j = -pa7Var.a1();
            this.b = j;
            this.c = pa7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.gk));
    }

    public final void c0() {
        hf9 hf9Var;
        hf9 hf9Var2;
        hf9 hf9Var3;
        hf9 hf9Var4;
        hf9 hf9Var5 = this.f;
        if (hf9Var5 != null) {
            int childCount = hf9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                hf9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(hf9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = hf9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                hf9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(hf9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = hf9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                hf9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(hf9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = hf9Var3.getAttachedScrapChildCount();
            while (true) {
                hf9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(hf9Var4.P(i));
                i++;
            }
            hf9Var4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.d0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
        vc7 vc7Var = this.c0;
        View subtitleTextView = vc7Var == null ? null : vc7Var.getSubtitleTextView();
        if (subtitleTextView instanceof qua) {
            ((qua) subtitleTextView).setLinkTextColor(nwb.w0(nwb.Ej, getResourceProvider()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ae  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        vc7 vc7Var;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lxb.h(nwb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        n54 n54Var = new n54(context, null);
        this.e = n54Var;
        n54Var.setText(kh6.M0(2131747837, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        la9 la9Var = new la9(context);
        this.T = la9Var;
        la9Var.setAutoRepeat(true);
        this.T.f(R.raw.statistic_preload, dv7.E1, dv7.E1, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i2 = nwb.Dj;
        lxb.X(textView, i2, getResourceProvider());
        textView.setTag(Integer.valueOf(i2));
        textView.setText(kh6.M0(2131748512, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = nwb.Ej;
        lxb.X(textView2, i3, getResourceProvider());
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(kh6.M0(2131748511, null));
        textView2.setGravity(1);
        this.U.addView(this.T, k1f.t(dv7.E1, dv7.E1, 1, 0, 0, 0, 20));
        this.U.addView(textView, k1f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, k1f.r(-2, -2, 1));
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, k1f.d(dv7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        hf9 hf9Var = new hf9(context, getResourceProvider());
        this.f = hf9Var;
        hf9Var.y1();
        hf9 hf9Var2 = this.f;
        byte b = 0;
        ra6 ra6Var = new ra6(1, false);
        this.h = ra6Var;
        hf9Var2.setLayoutManager(ra6Var);
        ((oua) this.f.getItemAnimator()).m = false;
        hf9 hf9Var3 = this.f;
        xc7 xc7Var = new xc7(this, context);
        this.d = xc7Var;
        hf9Var3.setAdapter(xc7Var);
        this.f.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new lk4(this, (byte) 14));
        this.f.setOnItemLongClickListener(new dp6(this, (byte) 12));
        this.f.setOnScrollListener(new qq2(this, (byte) 29));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, k1f.c(-1.0f, -1));
        this.b0.addView(this.e, k1f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, k1f.c(-1.0f, -1));
        bm.g3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new vc7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(bm.M(9.0f));
        this.Z = false;
        pa7 pa7Var = this.n;
        int i4 = 50;
        if (pa7Var.x4()) {
            i = i3;
        } else {
            if (!pa7Var.n5() && (pa7.S3(pa7Var.k) || pa7Var.M3() || pa7.L4(pa7Var.k))) {
                String str = pa7Var.Z4() ? pa7Var.k.media.webpage.type : null;
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = hf4.x(pa7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = hf4.x(pa7Var.p0, bm.a1(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = pa7.L4(pa7Var.k);
                        String s = hf4.s(null, x2);
                        if (pa7Var.z0 || ws3.q(this.currentAccount).d(pa7Var) || hf4.H(this.currentAccount).U(s)) {
                            int i5 = (pa7Var.D != 1 || x2 == null) ? 0 : x2.size;
                            ImageReceiver imageReceiver2 = this.X;
                            ws5 f = ws5.f(x2, pa7Var.n0);
                            ws5 f2 = ws5.f(x, pa7Var.n0);
                            i = i3;
                            imageReceiver2.Z(f, "50_50", f2, "50_50", null, i5, null, this.n, 0);
                            if (TextUtils.isEmpty(pa7Var.z)) {
                                charSequence = pa7Var.z;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(pa7Var.k.message);
                                CharSequence charSequence2 = pa7Var.v;
                                if (isEmpty) {
                                    charSequence = charSequence2;
                                } else {
                                    if (charSequence2.length() > 150) {
                                        charSequence2 = charSequence2.subSequence(0, dv7.f2);
                                    }
                                    charSequence = dy3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                                }
                            }
                            if (!pa7.L4(pa7Var.k) || pa7.S3(pa7Var.k)) {
                                vc7Var = this.c0;
                                if (vc7Var.getSubtitleTextView() != null) {
                                    vc7Var.getSubtitleTextView().setVisibility(8);
                                }
                            } else {
                                this.c0.setSubtitle(charSequence);
                            }
                        } else {
                            this.X.a0(null, null, ws5.f(x, pa7Var.n0), "50_50", null, this.n, 0);
                        }
                    }
                }
            }
            i = i3;
            if (TextUtils.isEmpty(pa7Var.z)) {
            }
            if (pa7.L4(pa7Var.k)) {
            }
            vc7Var = this.c0;
            if (vc7Var.getSubtitleTextView() != null) {
            }
        }
        if (this.Z || pa7Var.x4()) {
            this.c0.setRightAvatarPadding(-bm.M(3.0f));
        } else {
            i4 = 56;
        }
        this.actionBar.addView(this.c0, 0, k1f.d(-2, -1.0f, 51, !this.inPreviewMode ? i4 : 0.0f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(nwb.w0(i2, getResourceProvider()), nwb.w0(i, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof qua) {
            ((qua) subtitleTextView).setLinkTextColor(nwb.w0(i, getResourceProvider()));
        }
        lxb.l(this.actionBar, 1, nwb.G6, getResourceProvider());
        lxb.l(this.actionBar, 3, nwb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 10));
        this.c0.setOnClickListener(new sc7(this, b));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(pa7 pa7Var) {
        if (!pa7Var.x4() || !(pa7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            return false;
        }
        lu2.u(null, 2131744193, m41.b0(this), R.raw.story_bomb1, 36);
        return true;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                k0();
                this.a = chatFull;
                i0();
                h0();
                l0();
            }
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            this.W = this.H == null;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = gi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    pa7 pa7Var = new pa7(this.currentAccount, storyItem);
                    pa7Var.r0(false);
                    arrayList2.add(pa7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new pa7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            n54 n54Var = this.e;
            if (n54Var != null) {
                n54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final /* synthetic */ void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            this.W = this.H == null;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = gi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    pa7 pa7Var = new pa7(this.currentAccount, storyItem);
                    pa7Var.r0(false);
                    arrayList2.add(pa7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new pa7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            n54 n54Var = this.e;
            if (n54Var != null) {
                n54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            m0();
            return;
        }
        if (tLObject instanceof TL_stories.TL_stats_storyStats) {
            TL_stories.TL_stats_storyStats tL_stats_storyStats = (TL_stories.TL_stats_storyStats) tLObject;
            statsGraph = tL_stats_storyStats.views_graph;
            statsGraph2 = tL_stats_storyStats.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = hab.g0(statsGraph, kh6.M0(2131743115, null), 1, false);
        this.s = hab.g0(statsGraph2, kh6.M0(2131746051, null), 2, false);
        t9b t9bVar = this.r;
        if (t9bVar == null || t9bVar.d.a.length > 5) {
            m0();
            return;
        }
        this.E = false;
        TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
        t9b t9bVar2 = this.r;
        tL_loadAsyncGraph.token = t9bVar2.g;
        long[] jArr = t9bVar2.d.a;
        tL_loadAsyncGraph.x = jArr[jArr.length - 1];
        tL_loadAsyncGraph.flags |= 1;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new zb5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        c20 c20Var = new c20(this, (byte) 11);
        vc7 vc7Var = this.c0;
        arrayList.add(new nxb(vc7Var != null ? vc7Var.getTitleTextView() : null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Dj));
        vc7 vc7Var2 = this.c0;
        arrayList.add(new nxb(nwb.Ej, vc7Var2 != null ? vc7Var2.getSubtitleTextView() : null));
        arrayList.add(new nxb(this.f, 0, new Class[]{jp6.class}, new String[]{"statusColor"}, (Drawable[]) null, c20Var, nwb.y6));
        arrayList.add(new nxb(this.f, 0, new Class[]{jp6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, c20Var, nwb.n6));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        hab.n0(this.r, arrayList, c20Var);
        hab.n0(this.s, arrayList, c20Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        byte b = 1;
        this.F = true;
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            xc7Var.f();
        }
        pa7 pa7Var = this.n;
        if (pa7Var.x4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = pa7Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str = this.H;
            tL_getStoryPublicForwards.offset = str != null ? str : "";
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new tc7(this, b), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-pa7Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = pa7Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-pa7.B0(pa7Var.k));
        }
        String str2 = this.H;
        tL_getMessagePublicForwards.offset = str2 != null ? str2 : "";
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new tc7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        pa7 pa7Var = this.n;
        if (pa7Var.x4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = pa7Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-pa7Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = pa7Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-pa7.B0(pa7Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new tc7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isLightStatusBar() {
        return vo2.h(nwb.w0(nwb.d6, getResourceProvider())) > 0.699999988079071d;
    }

    public final void j0(View view) {
        if (view instanceof jp6) {
            jp6 jp6Var = (jp6) view;
            int w0 = nwb.w0(nwb.y6, getResourceProvider());
            int w02 = nwb.w0(nwb.n6, getResourceProvider());
            jp6Var.P = true;
            jp6Var.I = w0;
            jp6Var.J = w02;
            jp6Var.d(0);
        } else if (view instanceof r9b) {
            ((r9b) view).d();
            lxb.h(nwb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof ska;
            if (z && (view.getBackground() instanceof zo2) && (((zo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((zo2) view.getBackground()).a).setColor(nwb.w0(nwb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                zo2 zo2Var = new zo2(new ColorDrawable(nwb.w0(nwb.a7, getResourceProvider())), nwb.X0(a.b, R.drawable.greydivider, nwb.b7), 0, 0);
                zo2Var.x = true;
                view.setBackground(zo2Var);
            } else if (view instanceof cm1) {
                ((cm1) view).a();
            } else if (view instanceof yc7) {
                int i = yc7.d;
                ((yc7) view).a();
                lxb.h(nwb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof f54) {
            lxb.h(nwb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        pa7 pa7Var = this.n;
        boolean x4 = pa7Var.x4();
        vc7 vc7Var = this.c0;
        if (!x4) {
            vc7Var.setTitle(kh6.M0(2131746763, null));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
            if (M0 == null || this.Z) {
                return;
            }
            this.c0.setChatAvatar(M0);
            return;
        }
        vc7Var.setTitle(kh6.M0(2131744045, null));
        vc7 vc7Var2 = this.c0;
        if (vc7Var2.getSubtitleTextView() != null) {
            vc7Var2.getSubtitleTextView().setVisibility(8);
        }
        vc7 vc7Var3 = this.c0;
        vc7Var3.b = true;
        vc7Var3.setStoriesForceState(1);
        ArrayList arrayList = pa7Var.p0;
        if (arrayList != null) {
            this.c0.getAvatarImageView().j(ws5.f(hf4.x(arrayList, bm.a1(false), false, null, false), pa7Var.n0), "50_50", ws5.f(hf4.x(pa7Var.p0, 50, false, null, false), pa7Var.n0), "b1", 0, this.n);
            this.c0.setClipChildren(false);
            this.c0.getAvatarImageView().setScaleX(0.96f);
            this.c0.getAvatarImageView().setScaleY(0.96f);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 x = this.actionBar.x();
            ArrayList arrayList = x.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            x.removeAllViews();
            x.a(0, R.drawable.ic_ab_other).e(1, R.drawable.msg_stats, kh6.M0(2131743144, null));
        }
    }

    public final void m0() {
        qt qtVar = this.S;
        qtVar.clear();
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.P = -1;
        this.O = -1;
        this.R = 0;
        if (this.G && this.E) {
            bm.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new cx4((Object) this, (byte) 25));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            qtVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                qtVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                qtVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.R;
                int i5 = i4 + 1;
                this.R = i5;
                this.I = i4;
                this.J = i5;
                int size = arrayList.size() + i5;
                this.K = size;
                this.Q = size;
                this.R = size + 2;
                qtVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            xc7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            xi7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        dv7.f(this.currentAccount).b(this, dv7.V);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            xc7Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            vc7 vc7Var = this.c0;
            if (vc7Var != null) {
                vc7Var.i(nwb.w0(nwb.Dj, getResourceProvider()), nwb.w0(nwb.Ej, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public zc7(long j, pa7 pa7Var, boolean z) {
        super(null);
        this.w = new hr(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qt(0);
        this.a0 = new va7(this, (byte) 1);
        this.n = pa7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
