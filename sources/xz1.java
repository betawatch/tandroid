// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xz1 extends nx3 {
    public pc1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz1(ChatActivityEnterView chatActivityEnterView, Context context, wie wieVar) {
        super(context, wieVar);
        this.j2 = chatActivityEnterView;
    }

    @Override // nx3
    public final void F() {
        yz1 yz1Var = this.j2.R3;
        if (yz1Var != null) {
            yz1Var.N0();
        }
    }

    @Override // nx3
    public final void G() {
        yz1 yz1Var = this.j2.R3;
        if (yz1Var != null) {
            yz1Var.b();
        }
    }

    public final void K(Uri uri, String str) {
        yv1 yv1Var = this.j2.H3;
        Utilities.e.b(new up1(this, uri, nm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), yv1Var != null && yv1Var.C()), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var == null || yv1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        uu6 uu6Var = (uu6) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            nm.x1(this);
            nm.i3(new vz1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.s0().U1(null, yv1Var, chatActivityEnterView.N4);
            PhotoViewer.s0().p1(arrayList, 0, 2, false, new wz1(this, uu6Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(mk4 mk4Var, boolean z, int i, int i2) {
        xa7 threadMessage;
        xa7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        vc7 vc7Var = chatActivityEnterView.P0;
        if (vc7Var != null) {
            vc7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && yv1Var != null && pv1Var.f) {
            yv1Var.Jc();
            return;
        }
        yw5 yw5Var = (yw5) mk4Var.a;
        boolean hasMimeType = yw5Var.getDescription().hasMimeType("image/gif");
        j5 j5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri a = yw5Var.a();
            long j = chatActivityEnterView.I3;
            xa7 xa7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            vfa.S(j5Var, null, null, a, null, "image/gif", j, xa7Var, threadMessage2, null, chatActivityEnterView.N3, z, mk4Var, yv1Var != null ? yv1Var.h7() : null);
        } else {
            Uri a2 = yw5Var.a();
            long j2 = chatActivityEnterView.I3;
            xa7 xa7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            vfa.X(j5Var, a2, j2, xa7Var2, threadMessage, mk4Var, null, z, 0, yv1Var != null ? yv1Var.h7() : null);
        }
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.o(null, true, i, i2, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        boolean z = false;
        if (this.j2.e0) {
            return false;
        }
        if (keyEvent.getAction() == 0 && keyEvent.isCtrlPressed() && !keyEvent.isAltPressed()) {
            int i2 = 4;
            if (keyEvent.isShiftPressed()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            i = 8;
                        }
                        i = 0;
                    } else {
                        i = 256;
                    }
                    if (!z) {
                    }
                    if (z) {
                    }
                }
                i = 4;
                if (!z) {
                }
                if (z) {
                }
            } else {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 != 30) {
                    if (keyCode2 != 33) {
                        if (keyCode2 == 37) {
                            i = 2;
                        } else if (keyCode2 != 39) {
                            if (keyCode2 == 49) {
                                i = 16;
                            }
                            i = 0;
                        } else {
                            i = 0;
                            z = true;
                        }
                    }
                    i = 4;
                } else {
                    i = 1;
                }
                if ((!z || i != 0) && getSelectionStart() != getSelectionEnd()) {
                    if (z) {
                        E(null);
                        return true;
                    }
                    if (getText() != null) {
                        int selectionStart = getSelectionStart();
                        int selectionEnd = getSelectionEnd();
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            if (selectionStart > selectionEnd) {
                                selectionEnd = selectionStart;
                                selectionStart = selectionEnd;
                            }
                            if (selectionStart < selectionEnd) {
                                if ((c(selectionStart, selectionEnd) & i) == 0) {
                                    if (i == 4) {
                                        i2 = 49435;
                                    } else if (i == 16384) {
                                        i2 = 32772;
                                    } else if (i == 32768) {
                                        i2 = 16388;
                                    }
                                    b(i2, selectionStart, selectionEnd);
                                    a(i, selectionStart, selectionEnd);
                                    return true;
                                }
                                b(i, selectionStart, selectionEnd);
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final wie getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            yv1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if ((chatActivityEnterView.T2 != null) || chatActivityEnterView.o9) {
                oy3.b(editorInfo, null);
            } else {
                oy3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return koh.a(onCreateInputConnection, editorInfo, new ld1((Object) this, (byte) 15));
        } catch (Throwable th) {
            tg4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // nx3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.j2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.q2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        yz1 yz1Var = this.j2.R3;
        if (yz1Var != null) {
            yz1Var.B();
        }
    }

    @Override // rx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        g16 g16Var;
        uy1 uy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.m();
        }
        ux1 ux1Var = chatActivityEnterView.U0;
        if (ux1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (uy1Var = chatActivityEnterView.I0) == null || uy1Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (ux1Var.x != z) {
                ux1Var.x = z;
                ux1Var.invalidate();
            }
            if (z || (g16Var = chatActivityEnterView.Q8) == null) {
                return;
            }
            g16Var.v();
            chatActivityEnterView.Q8 = null;
        }
    }

    @Override // nx3, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        final byte b = 0;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                pc1 pc1Var = this.i2;
                if (pc1Var == null) {
                    pc1Var = new pc1(this);
                    this.i2 = pc1Var;
                    pc1Var.h = new Runnable(this) { // from class: uz1
                        public final /* synthetic */ xz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            xz1 xz1Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = xz1Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = xz1Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                pc1Var.i = false;
                pc1Var.c = 0;
                pc1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.o2(nm.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.v1();
                    return true;
                }
                chatActivityEnterView.g2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                nm.i3(new Runnable(this) { // from class: uz1
                    public final /* synthetic */ xz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        xz1 xz1Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = xz1Var.j2;
                                float f = ChatActivityEnterView.s9;
                                chatActivityEnterView2.p2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = xz1Var.j2;
                                chatActivityEnterView3.d4 = false;
                                chatActivityEnterView3.v1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.Y0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = nm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // rx3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        zua zuaVar = this.j2.e2;
        if (zuaVar.getForeground() != null) {
            zuaVar.invalidateDrawable(zuaVar.getForeground());
        }
    }
}
